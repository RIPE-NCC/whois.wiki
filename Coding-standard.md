In general, we follow the standard Java Coding Standard: [Code Conventions for the Java Programming Language](http://www.oracle.com/technetwork/java/codeconv-138413.html), with the following exceptions.

### Code Format
* Use modern IDE (import organisation, variable expansion, code generation features are essential)
* Wrap long lines where it makes sense (at a method call). Disable automatic line wrapping in IDE; break it where you think it improves readability.
* Don't include unnecessary comments, code should be self-documenting.
* Use readable variable names, which are descriptive of the purpose.
* Don't embed tab characters, expand tabs to 4 spaces. No extra/trailing whitespace.
* When in doubt, look at existing code & follow conventions.

### File Naming Conventions
* Unit Test classes are named `<Component>Test.java`, located under src/test/java.
* Java Integration test classes are named <Functionality>TestIntegration.java, also under src/test/java.
* Groovy Integration tests are named <Functionality>Spec.groovy, under src/test/groovy.

### Testing
* Use Hamcrest assertions (ie assertThat(..., is(..)) instead of assertEquals(..,..))