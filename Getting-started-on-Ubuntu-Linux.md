# Install packages

As root, install a set of packages already available in the Ubuntu Linux repositories:

`sudo apt-get install git maven oracle-java8-jdk mariadb-client-5.5 mariadb-server-5.5`

# Set up MariaDB

Copy `tools/ripedb.cnf` to `/etc/mysql/conf.d` and restart mariadb.

Create a user that is used in the test suite:
```
CREATE USER 'dbint'@'localhost' IDENTIFIED BY '';
GRANT ALL PRIVILEGES ON *.* TO 'dbint'@'localhost';
```
[Continue to Development](Development)