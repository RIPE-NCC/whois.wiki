* For Mac OS X create or update the file `~/.bash_profile`.
* Some paths may need to be modified based on your local configuration.
* Source init script after making changes: `. ~/.bash_profile`.

## Java
* Download and install JDK 1.8
* Make sure that running 'java -version' reports Java 1.8.

## Maven
* Download and install Maven 3 (http://maven.apache.org)
* Maven needs more memory by default to complete the build.
 * Update ~/.bash_profile and add: export MAVEN_OPTS=-Xmx1024m

## Git 
* Download and install Git (http://git-scm.com)

### Bash extension (optional)
* Download Git completion (https://github.com/git/git/blob/master/contrib/completion/git-completion.bash)
* Follow instructions in `git-completion.bash` for installation
* Download and install Git bash (https://github.com/git/git/blob/master/contrib/completion/git-prompt.sh)
* Update `~/.bash_profile`

```bash
# Git
. /usr/local/git/contrib/completion/git-completion.bash
. /usr/local/git/contrib/completion/git-prompt.sh
PS1='\u@local:\w$(__git_ps1 " (%s)")\$ '
````

## MariaDB 5.5

### Installation & Configuration

There are multiple ways to install MariaDB on OS X.

#### Using Brew (http://brew.sh)
 * `brew install mariadb`

#### Using MacPorts (https://www.macports.org/)
 * `port install mariadb; port install mariadb-server`

#### Configuration

Set the following variables in the MariaDB configuration (location varies depending on installation method, for example /opt/local/etc/mariadb/my.cnf for MacPorts)

* max_allowed_packet = 20M
 * We need big packet sizes as some objects are very big
 * Default is 1M 
 * Ref. https://mariadb.com/kb/en/mariadb/server-system-variables/#max_allowed_packet

* wait_timeout = 31536000
 * Time in seconds that the server waits for a connection to become active before closing it.
 * Default is 28800 (8 hours) 
 * Ref. https://mariadb.com/kb/en/mariadb/server-system-variables/#wait_timeout

* innodb_buffer_pool_size = 2356M
 * as we only have innodb databases, this should be set to use all the remaining memory available
 * leave some memory for the OS, and the Whois Java process, and check for swap activity
 * default is 128MB
 * Ref. https://mariadb.com/kb/en/mariadb/xtradbinnodb-server-system-variables/#innodb_buffer_pool_size

* innodb_additional_mem_pool_size = 32M
 * Make sure it is big enough to store data about all your InnoDB tables (you will see warnings in the error log if the server is using OS memory instead)
 * defaults to 8MB
 * Ref. https://mariadb.com/kb/en/xtradbinnodb-server-system-variables/#innodb_additional_mem_pool_size

Restart MariaDB once all configuration changes have been made.

Optionally, you can load mariadb to start it and also with every boot of the system
 * `sudo port load mariadb-server`

### Configure access to the database
* Check if MariaDB is working `mysqladmin -u root -p ping`
* Login to mysql using `mysql -u root -p`
* Create user dbint with no (empty) password

```sql
CREATE USER 'dbint'@'localhost' IDENTIFIED BY '';
GRANT ALL PRIVILEGES ON *.* TO 'dbint'@'localhost';
FLUSH PRIVILEGES;
````
Logout with `CTRL+D`


Also:
* Copy tools/ripedb.cnf to /etc/mysql/conf.d and restart mysql (This file is in the Whois git repository, skip to https://github.com/RIPE-NCC/whois/wiki/Development for details)

# Prepare /export directory

Some tests need /export directory to be readable/writable by your user:
```bash
sudo mkdir /export
sudo chown YOUR_USERNAME /export
````

[Continue to Development](https://github.com/RIPE-NCC/whois/wiki/Development)