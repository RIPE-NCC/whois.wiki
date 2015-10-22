* For Mac OS X create or update the file `~/.bash_profile`.
* Some paths may need to be modified based on your local configuration.
* Source init script after making changes: `. ~/.bash_profile`.

## Java
* Download and install JDK 1.7
* Make sure that running 'java -version' reports Java 1.7.

## Maven
* Download and install Maven 3 (http://maven.apache.org)
* Update `~/.bash_profile`:
```bash
function mci() { mvn clean install "$@" ;}
export MAVEN_OPTS=-Xmx1024m
````
 * In the shell, 'mci' can be used instead of typing 'mvn clean install'
 * Maven needs more memory by default to complete the build.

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

## MySQL 5.1

### Installation
There are multiple ways to install MySQL on OS X, we will cover how to do this with Brew (http://brew.sh).
Since MySQL5.1 is not the latest MySQL version on Brew there there is an extra step you will need to in order to create the necessary symlinks.
* `brew install homebrew/version/mysql51`
* `brew link mysql51 —force`
Brew will provide you with the steps required for initial base configuration of MySQL.

## Configuration
* Copy tools/ripedb.cnf to /etc/mysql/conf.d and restart mysql.

* Check if MySQL is working `mysqladmin -u root -p ping`
* Login to mysql using `mysql -u root -p`
* Create user dbint without a password

```sql
CREATE USER 'dbint'@'localhost' IDENTIFIED BY '';
GRANT ALL PRIVILEGES ON *.* TO 'dbint'@'localhost';
FLUSH PRIVILEGES;
````
Logout with `CTRL+D`


Also:
* Copy tools/ripedb.cnf to /etc/mysql/conf.d and restart mysql (This file is in the Whois GIT repository, skip to https://github.com/RIPE-NCC/whois/wiki/Development for details)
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