# Install standard java development tools

`sudo apt-get install maven openjdk-7-doc openjdk-7-jdk openjdk-7-source git mysql-server mysql-client`

Note, we are exclusively using InnoDB from mysql. For development it is recommended to add the following line to the `[mysqld]` section of `/etc/mysql/my.cnf`:

```
innodb_flush_log_at_trx_commit=2
````

# Add mysql user
```
CREATE USER 'dbint'@'localhost' IDENTIFIED BY '';
GRANT ALL PRIVILEGES ON *.* TO 'dbint'@'localhost';
````

This user is used in the test suite.

[Continue to Development](https://github.com/RIPE-NCC/whois/wiki/Development)