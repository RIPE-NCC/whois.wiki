# Requirements
* your own `whois.jar`, compiled from source
* role user to run whois-server (by default, `dbase`)
* whois root directory, owned by role user
* mysql set up (for more instructions, see [Getting Started](https://github.com/RIPE-NCC/whois/wiki/Getting-Started)
* `snmp.acl` set up (if snmp monitoring needed)
* `hazelcast.xml` present (if non default hazelcast config needed)
* `log4j.xml` set up
* `properties` set up
* `logrotate.conf` set up
* `var` directory created

# Directory layout

If everything is set up correctly, your whois root directory looks like this:

<pre>
-rw-------. 1     9162 Apr  4 12:57 hazelcast.xml
-rw-------. 1     4139 Apr 16 12:30 log4j.xml
-rw-------. 1      381 Apr 16 12:30 logrotate.conf
-rw-r--r--. 1     5715 Apr 26 11:20 properties
-rw-------. 1       94 Aug  2  2012 snmp.acl
drwxr-xr-x. 4     4096 Apr  4 13:01 var
-rw-r--r--. 1 31206796 Apr 16 14:18 whois.jar
</pre>

# Init script

You can find an init script example in the repository, called `whois.init`.
The init script relies on inetnum 0/0 being present in the database, or it will give an error on startup.
The init script requires the following unix utilities:
* `logrotate`
* `pgrep`
* `/usr/lib/sendmail`-compatible mailer, like exim
* JMXTerm to access JMX console (`jmxterm-1.0-alpha-4-uber.jar`)


