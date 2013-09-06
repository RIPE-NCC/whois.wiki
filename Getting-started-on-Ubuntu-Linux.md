# Install packages

As root, install a set of packages already available in the Ubuntu Linux repositories:

`sudo apt-get install git maven openjdk-7-doc openjdk-7-jdk openjdk-7-source git mysql-server mysql-client`

# Set up MySQL

Note: we are exclusively using the InnoDB storage engine.

For development it is recommended to add the following line to the `[mysqld]` section of `/etc/mysql/my.cnf`:

```
innodb_flush_log_at_trx_commit=2
```

Create a user that is used in the test suite:

```
CREATE USER 'dbint'@'localhost' IDENTIFIED BY '';
GRANT ALL PRIVILEGES ON *.* TO 'dbint'@'localhost';
```

That's it!

[Continue to Development](https://github.com/RIPE-NCC/whois/wiki/Development)