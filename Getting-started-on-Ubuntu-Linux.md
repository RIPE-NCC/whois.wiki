# Install packages

As root, install a set of packages already available in the Ubuntu Linux repositories:

`sudo apt-get install git maven openjdk-7-doc openjdk-7-jdk openjdk-7-source mysql-server mysql-client`

# Set up MySQL

Copy `tools/ripedb.cnf` to `/etc/mysql/conf.d` and restart mysql.

Create a user that is used in the test suite:
```
CREATE USER 'dbint'@'localhost' IDENTIFIED BY '';
GRANT ALL PRIVILEGES ON *.* TO 'dbint'@'localhost';
```

[Continue to Development](https://github.com/RIPE-NCC/whois/wiki/Development)