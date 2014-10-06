How to configure a RIPE-GRS mirror.

- First follow the whois [[installation instructions|installation instructions]] here, to have a working whois installation. 

- Clone the whois repository and create a release build using 'mvn clean install -Prelease', the whois shaded jar is in whois-db/target.

- Create a LOCAL database, and a WHOIS_MIRROR_RIPE_GRS database, and create tables in both using the whois_schema.sql script.

- Configure the properties file as follows (you will need to customise the example whois.properties):

```
whois.source=LOCAL
...
grs.sources=RIPE-GRS
grs.sources.dummify=
...
grs.import.sources=RIPE-GRS
grs.import.enabled=true
...
grs.import.ripe.resourceDataUrl=ftp://ftp.ripe.net/ripe/stats/delegated-ripencc-extended-latest
grs.import.ripe.download=ftp://ftp.ripe.net/ripe/dbase/ripe.db.gz
grs.import.ripe.source=RIPE-GRS
...
whois.db.master.url=jdbc:mysql://localhost/LOCAL;driver=com.mysql.jdbc.Driver
...
whois.db.slave.url=jdbc:mysql://localhost/LOCAL
...
whois.db.grs.master.baseurl=jdbc:mysql://localhost/WHOIS_MIRROR
whois.db.grs.slave.baseurl=jdbc:mysql://localhost/WHOIS_MIRROR
...
```

Start whois, using either the `./whois.init start` command or something like the following command:

```
java -Dwhois -Xms1024m -Xmx8g -XX:PermSize=256m -XX:MaxPermSize=256m -XX:+UseG1GC -Dwhois.config=properties -Dlog4j.configuration=file:log4j.xml -jar whois.jar
```

- The GRS import will run automatically every midnight. Or, connect to the process using JMX, and start the GRS import.

```
$ java -jar jmxterm-<version>-uber.jar
> open <pid>
> bean net.ripe.db.whois:name=GrsImport
> run grsImport "RIPE-GRS" "test"
#calling operation grsImport of mbean net.ripe.db.whois:name=GrsImport
#operation returns:
GRS import started
```

- Monitor progress by checking the log4j console output, the import will take around 2 hours to complete.

- You can query for objects in the mirror using for example:

```
-s RIPE-GRS 82.185.158.240 - 82.185.158.247
--resource 82.185.158.240 - 82.185.158.247
```