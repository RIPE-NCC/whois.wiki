* For Mac OS X create or update the file `~/.bash_profile`.
* Some paths may need to be modified based on your local configuration.
* Source init script after making changes: `. ~/.bash_profile`.

<i>It is recommended that for quick installation of necessary following binaries use one of package managers:
  * Brew(http://brew.sh)
  * MacPorts(https://www.macports.org/)</i>

## Java
* Run `brew install java` or `port install java` or
download and install manually Oracle JDK 1.8 from http://www.oracle.com/technetwork/java/index.html
* Make sure that running 'java -version' reports Java 1.8.

## Maven
* Run `brew install maven` or `port install maven` or download and install manually Maven 3 (http://maven.apache.org)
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

### Installation

There are multiple ways to install MariaDB on OS X.

#### Using [Brew](http://brew.sh)
 * `brew install mariadb`

#### Using [MacPorts](https://www.macports.org/)
 * `port install mariadb; port install mariadb-server`
 * Optionally, you can load mariadb to start it and also with every boot of the system
  * `sudo port load mariadb-server`
 * Start MariaDB manually
  * `cd /opt/local; sudo /opt/local/lib/mariadb/bin/mysqld_safe --datadir='/opt/local/var/db/mariadb' &`

### Configuration

[Configure MariaDB](https://github.com/RIPE-NCC/whois/wiki/Configure-MariaDB)

# Prepare /export directory

Some tests need /export directory to be readable/writable by your user:
```bash
sudo mkdir /export
sudo chown YOUR_USERNAME /export
````

[Continue to Development](https://github.com/RIPE-NCC/whois/wiki/Development)
