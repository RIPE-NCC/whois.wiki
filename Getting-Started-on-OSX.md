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

Copy mariadb configuration with the following:
 * `cp tools/ripedb.cnf /etc/mysql/conf.d`
 * and restart mariadb

#### Using MacPorts (https://www.macports.org/)
 * `port install mariadb; port install mariadb-server`

Optionally, you can load mariadb to start it and also with every boot of the system
 * `sudo port load mariadb-server`

Change the default configuration that does not allow TCP connections with the 'skip-networking' config directive. Configuration mariadb with network settings with the following
 * `sudo cp tools/ripedb.cnf /opt/local/etc/mariadb/my.cnf`
 * and restart mariadb.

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