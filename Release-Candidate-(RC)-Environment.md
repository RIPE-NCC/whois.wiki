The Whois RC Environment has been set up to accommodate near-live environment testing.

### Urls
command line: whois-rc.ripe.net, port 43  
command line, test database: whois-test-rc.ripe.net, port 43  
syncupdates: http(s)://syncupdates-rc.db.ripe.net   
syncupdates, test database: http(s)://syncupdates-test-rc.db.ripe.net   
REST API:    http(s)://rest-rc.db.ripe.net  
REST API, test: http(s)://rest-test-rc.db.ripe.net  
webapplication: http://rc.db.ripe.net  
mailupdates: rc-dbm@ripe.net  

### Differences from live Whois
* For each mntner in the RC Database, the passwords have been set to the mntner id. For example, the object:  
inetnum: 193.0.0.0 - 193.0.7.255  
....  
mnt-by: ninja-mnt  
....  
can be changed by supplying the password: ninja-mnt. Regardless of the passwords used in the live database, in the RC Database they have been adjusted to reflect the mntner id.
* The databases are snapshots of live Whois data, dummified in the beginning of each new testing period. The dummification of personal data follows the rules described here: 'Proposed algorithm' https://labs.ripe.net/Members/kranjbar/proposed-improvements-to-dummification-of-personal-data-in-the-ripe-database 
* No emails are sent from the RC system. This means:  
	no response from mailupdates submit to the RC Database
	no ack or notify emails are sent by the RC Database

### Notes

As in the live Whois database Access Control Lists (ACLs) are active. Even though the personal data in the RC Database is dummified, ACLs are active to ensure it operates in the same way as the production system.

Even though the RC Database contains a snapshot of the live data from the start of the testing period, no changes made to the RC Database will have any impact on the live RIPE Database data. The two are completely separated.

Any scripts or automated processes you use to maintain your data in the RIPE Database can be used with the RC Database. Simply adjust the URLs accordingly. The whole purpose is to allow you to test your processes as closely as possible to the real database using the newly developed and released software.