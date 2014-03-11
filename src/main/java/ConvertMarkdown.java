import com.lowagie.text.DocumentException;
import org.apache.commons.io.IOUtils;
import org.apache.xalan.xsltc.trax.SAX2DOM;
import org.ccil.cowan.tagsoup.Parser;
import org.pegdown.Extensions;
import org.pegdown.LinkRenderer;
import org.pegdown.ParsingTimeoutException;
import org.pegdown.PegDownProcessor;
import org.pegdown.ToHtmlSerializer;
import org.pegdown.VerbatimSerializer;
import org.pegdown.ast.CodeNode;
import org.pegdown.ast.RootNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;
import org.xhtmlrenderer.pdf.ITextRenderer;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import javax.xml.parsers.ParserConfigurationException;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.FileSystems;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Map;

public class ConvertMarkdown {

    private static final Logger LOGGER = LoggerFactory.getLogger(ConvertMarkdown.class);

    public static void main(String args[]) throws Exception {

        final File target = new File("target");
        Files.createDirectories(target.toPath());

        Files.walkFileTree(FileSystems.getDefault().getPath(getUserDir()), new SimpleFileVisitor<Path>() {
            @Override
            public FileVisitResult visitFile(final Path path, final BasicFileAttributes attrs) throws IOException {
                if (path.toString().endsWith(".md")) {
                    try {
                        final String filename = path.getFileName().toString();
                        final String input = new String(Files.readAllBytes(path));

                        LOGGER.info(filename);

                        generatePdf(input, new File(target, String.format("%s.pdf", filename)));
                        generateHtml(input, new File(target, String.format("%s.html", filename)));

                    } catch (Exception e) {
                        LOGGER.info("Ignoring {} ({})", path.toString(), e.getMessage());
                    }
                }
                return FileVisitResult.CONTINUE;
            }
        });
    }

    private static void generatePdf(final String input, final File output) throws SAXException, IOException, ParserConfigurationException, DocumentException {
        renderPdf(
                convertFromHtmlToDocument(convertFromMarkdownToHtml(input)),
                output);
    }

    private static void generateHtml(final String input, final File output) throws IOException {
        FileWriter fileWriter = null;
        try {
            fileWriter = new FileWriter(output);
            fileWriter.write(convertFromMarkdownToHtml(input));
        } finally {
            IOUtils.closeQuietly(fileWriter);
        }
    }

    private static String convertFromMarkdownToHtml(final String markdown) {
        final GithubPegDownProcessor markdownProcessor = new GithubPegDownProcessor(Extensions.ALL);
        return "<html><body>" + markdownProcessor.markdownToHtml(markdown) + "</body></html>";
    }

    private static Document convertFromHtmlToDocument(final String html) throws SAXException, IOException, ParserConfigurationException {
        final Parser parser = new Parser();
        final SAX2DOM sax2dom = new SAX2DOM();

        parser.setContentHandler(sax2dom);
        parser.setFeature(Parser.namespacesFeature, false);
        parser.parse(new InputSource(new ByteArrayInputStream(html.getBytes())));

        return (Document)sax2dom.getDOM();
    }

    private static void renderPdf(final Document document, final File output) throws IOException, DocumentException {
        OutputStream outputStream = null;
        try {
            final ITextRenderer renderer = new ITextRenderer();
            renderer.setDocument(document, null);
            renderer.layout();
            outputStream = new FileOutputStream(output);
            renderer.createPDF(outputStream);
        } finally {
            IOUtils.closeQuietly(outputStream);
        }
    }

    private static String getUserDir() {
        return System.getProperty("user.dir");
    }

    private static class GithubPegDownProcessor extends PegDownProcessor {

        public GithubPegDownProcessor(int options) {
            super(options);
        }

        @Override
        public String markdownToHtml(char[] markdownSource, LinkRenderer linkRenderer, Map<String, VerbatimSerializer> verbatimSerializerMap) {
            try {
                RootNode astRoot = parseMarkdown(markdownSource);
                return new GithubHtmlSerializer(linkRenderer, verbatimSerializerMap).toHtml(astRoot);
            } catch(ParsingTimeoutException e) {
                return null;
            }
        }
    }

    private static class GithubHtmlSerializer extends ToHtmlSerializer {

        public GithubHtmlSerializer(final LinkRenderer linkRenderer, final Map<String, VerbatimSerializer> verbatimSerializers) {
            super(linkRenderer, verbatimSerializers);
        }

        @Override
        public void visit(CodeNode node) {
            printer.print("\n<pre><code>");
            printer.printEncoded(removeLanguageIdentifier(node.getText()));
            printer.print("</code></pre>\n");
        }

        private String removeLanguageIdentifier(final String text) {
            return text.replaceFirst(".*", "");
        }
    }

}
