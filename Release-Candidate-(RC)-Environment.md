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
* The mntner passwords has been set to the mntner id. Ex, the object:  
inetnum: 193.0.0.0 - 193.0.7.255  
....  
mnt-by: ninja-mnt  
....  
can be changed by supplying the password: ninja-mnt
* The databases are snapshots of live Whois data, dummified in the beginning of each new testing period. The dummification of personal data follows the rules described here: 'Proposed algorithm' https://labs.ripe.net/Members/kranjbar/proposed-improvements-to-dummification-of-personal-data-in-the-ripe-database 
* No emails are sent from the system. This means:  
	no response from mailupdates  
	no ack or notify emails are sent  

As in the live Whois database ACLs are active.	 