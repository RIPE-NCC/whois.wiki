* For Mac OS X create or update the file `~/.bash_profile`.
* Some paths may need to be modified based on your local configuration.
* Source init script after making changes: `. ~/.bash_profile`.

## Java
* Download and install JDK 1.8
* Make sure that running 'java -version' reports Java 1.8.

## Maven
* Download and install Maven 3 (http://maven.apache.org)
* Maven needs more memory by default to complete the build.
 * Update ~/.bash_profile
```
export MAVEN_OPTS=-Xmx1024m
```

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

### Installation
There are multiple ways to install MariaDB on OS X, we will cover how to do this with Brew (http://brew.sh).
* `brew install homebrew/version/mariadb55`

## Configuration
* Copy tools/ripedb.cnf to /etc/mysql/conf.d and restart mariadb.

* Check if MariaDB is working `mysqladmin -u root -p ping`
* Login to mysql using `mysql -u root -p`
* Create user dbint without a password

```sql
CREATE USER 'dbint'@'localhost' IDENTIFIED BY '';
GRANT ALL PRIVILEGES ON *.* TO 'dbint'@'localhost';
FLUSH PRIVILEGES;
````
Logout with `CTRL+D`


Also:
* Copy tools/ripedb.cnf to /etc/mysql/conf.d and restart mysql (This file is in the Whois git repository, skip to https://github.com/RIPE-NCC/whois/wiki/Development for details)
* If at one point there is a problem from mysql like 'too many open files' then edit the file sysctl.conf under /etc (or create if it does not exist):

```bash
vi /etc/sysctl.conf
````

and add the contents
```bash
sysctl -w kern.maxfiles=1048600
sysctl -w kern.maxfilesperproc=1048576
````

# Prepare /export directory

Some tests need /export directory to be readable/writable by your user:
```bash
sudo mkdir /export
sudo chown YOUR_USERNAME /export
````
## Logrotate
Logrotate is no more installed by default in OSX, but you can install it using 
```bash
sudo port install logrotate
```
[Continue to Development](https://github.com/RIPE-NCC/whois/wiki/Development)