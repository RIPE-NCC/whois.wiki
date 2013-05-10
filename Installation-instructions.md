# Requirements
* your own whois.jar, compiled from source
* role user to run whois-server (by default, dbase)
* whois root directory, owned by role user
* mysql setup (for more instructions, see [Getting Started](https://github.com/RIPE-NCC/whois/wiki/Getting-Started)
* snmp.acl set up (if snmp monitoring needed)
* hazelcast.xml present (if non default hazelcast config needed)
* properties present and adjusted
* var directory created

# Directory layout

If everything is set up correctly, your whois root directory looks like this:

> drwxr-xr-x.  3 dbase database 4096 May  8 14:48 .
> drwxr-x--x. 12 dbase database 4096 May  7 10:43 ..
> -rw-------.  1 dbase database 9162 Apr  4 12:57 hazelcast.xml
> lrwxrwxrwx.  1 dbase database   31 Apr  5 11:40 log4j.xml -> ../whois-common/log4j-whois.xml
> -rw-r--r--.  1 dbase database 5715 Apr 26 11:20 properties
> lrwxrwxrwx.  1 dbase database   24 Apr  5 11:41 snmp.acl -> ../whois-common/snmp.acl
> drwxr-xr-x.  4 dbase database 4096 Apr  4 13:01 var
> lrwxrwxrwx.  1 dbase database   25 Apr  5 11:41 whois.jar -> ../whois-common/whois.jar
