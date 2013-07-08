Getting started with whois database development.

# Local environment

## Open your shell init script to make changes specified in each paragraphs

* For Mac OS X create or update the file `~/.bash_profile`.
* Some paths may need to be modified based on your local configuration.
* Source init script after making changes `. ~/.bash_profile`.

## Java
* Download and install JDK 1.6
* Update init script

```bash
# Java
export JAVA_HOME=/Library/Java/JavaVirtualMachines/1.6.0_33-b03-424.jdk/Contents/Home
````

## Maven
* Download and install Maven 3 (http://maven.apache.org)
* Update init script:

```bash
# Maven
function mci() { mvn clean install "$@" ;}
export MAVEN_OPTS=-Xmx1024m
````

 * In the shell, 'mci' can be used instead of typing 'mvn clean install'
 * Maven needs more memory by default to complete the build.

### Configure a mirror close to your location
If you have access to the ripe repository, update your maven settings in `~/.m2/settings.xml`

```bash
<settings>
  <mirrors>
    <mirror>
      <id>ripe-db-repo</id>
      <url>http://tools.db.ripe.net/artifactory/repo</url>
      <mirrorOf>external:*</mirrorOf>
    </mirror>
  </mirrors>
</settings>
````

## Git 
* Download and install Git (http://git-scm.com)

### Bash extension (optional)
* Download Git completion (https://github.com/git/git/blob/master/contrib/completion/git-completion.bash)
* Follow instructions in `git-completion.bash` for installation
* Download and install Git bash (https://github.com/git/git/blob/master/contrib/completion/git-prompt.sh)
* Update init script

```bash
# Git
. /usr/local/git/contrib/completion/git-completion.bash
. /usr/local/git/contrib/completion/git-prompt.sh
PS1='\u@local:\w$(__git_ps1 " (%s)")\$ '
````

## MySQL

### Installation
* Install Mysql locally (we are using 5.1.61 in production)

#### MacPorts (recommended)
```bash
sudo port install mysql5-server 
````

To start MySQL at boot time (recommended)

```bash
sudo launchctl load -w /Library/LaunchDaemons/org.macports.mysql5.plist
````

or

```bash
sudo port load mysql5-server
````


Add aliasses for starting / stopping in init script (optional)

```bash
#MySQL
alias mysqlstart='sudo /opt/local/share/mysql5/mysql/mysql.server start'
alias mysqlstop='sudo /opt/local/share/mysql5/mysql/mysql.server stop'
````

```bash
mysqlstart
````
#### Homebrew
See http://mxcl.github.com/homebrew/

#### Installer
http://dev.mysql.com/doc/refman/5.1/en/macosx-installation.html

## Configuration

If installed using MacPorts, the commands get an additional version number, e.g. `mysqladmin` becomes `mysqladmin5`

* Check if MySQL is working `mysqladmin -u root -p ping`
* Login to mysql using `mysql -u root -p`
* Create user dbint without a password

```sql
CREATE USER 'dbint'@'localhost' IDENTIFIED BY '';
GRANT ALL PRIVILEGES ON *.* TO 'dbint'@'localhost';
FLUSH PRIVILEGES;
````

* Logout `CTRL+D`

# Prepare /export directory

Some tests need /export directory to be readable/writable by your user:
```bash
sudo mkdir /export
sudo chown YOUR_USERNAME /export
````

# Building whois

```bash
git clone git@github.com:RIPE-NCC/whois.git
cd whois
mvn clean install
````

## Goals

There are multiple goals for different types of tests

* unit tests: `mvn clean install`
* integration tests: `mvn clean install -Pintegration`
* unit + integration tests: `mvn clean install -Pall`
* functional tests: `mvn clean install -Pendtoend`

## Release

To make a release use `mvn clean install -Prelease`

The release jar will be created in `whois-db/target/whois-db-<pom-xml-version>.jar`

# Configuring your IDE

* Install IntelliJ IDEA http://www.jetbrains.com/idea/download/
* Import project
* Point to local whois git repository
* Import using Maven pom

If there are compilation errors, make sure to perform a maven build first, since it will generate required sources:

```bash
mvn clean install
````