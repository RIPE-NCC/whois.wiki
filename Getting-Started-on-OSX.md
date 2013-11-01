* For Mac OS X create or update the file `~/.bash_profile`.
* Some paths may need to be modified based on your local configuration.
* Source init script after making changes: `. ~/.bash_profile`.

## Java
* Download and install JDK 1.7
* Add the following to `~/.bash_profile` (with the correct path)

```bash
export JAVA_HOME=/Library/Java/JavaVirtualMachines/<version>.jdk/Contents/Home
````

## Maven
* Download and install Maven 3 (http://maven.apache.org)
* Update `~/.bash_profile`:
```bash
function mci() { mvn clean install "$@" ;}
export MAVEN_OPTS=-Xmx1024m
````
 * In the shell, 'mci' can be used instead of typing 'mvn clean install'
 * Maven needs more memory by default to complete the build.

### Configure a mirror close to your location
If you have access to the ripe repository, update your maven settings in `~/.m2/settings.xml`. Create the file if it does not exist.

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
* Update `~/.bash_profile`

```bash
# Git
. /usr/local/git/contrib/completion/git-completion.bash
. /usr/local/git/contrib/completion/git-prompt.sh
PS1='\u@local:\w$(__git_ps1 " (%s)")\$ '
````

## MySQL

### Installation
* Install Mysql locally

#### MacPorts (recommended)
```bash
sudo port install mysql5-server 
````
The above command requires certain components from Xcode to be installed. 
Therefore: 
- install Xcode from App Store.
- Accept the License Agreement (some content is being installed when you press "accept/agree") 
- From Xcode->Preferences->Download->Components add the Command Line Tools and press the button "Check and install now".
- Try to port install mysql5-server again.



To start MySQL at boot time (recommended)

```bash
sudo launchctl load -w /Library/LaunchDaemons/org.macports.mysql5.plist
````

or

```bash
sudo port load mysql5-server
````


Add aliases for starting / stopping in `~/.bash_profile` (optional)

```bash
#MySQL
alias mysqlstart='sudo /opt/local/share/mysql5/mysql/mysql.server start'
alias mysqlstop='sudo /opt/local/share/mysql5/mysql/mysql.server stop'
alias mysql='mysql5'
````

```bash
mysqlstart
````
#### Homebrew
See http://mxcl.github.com/homebrew/

#### Installer
http://dev.mysql.com/doc/refman/5.1/en/macosx-installation.html

Install also the MySQLStartupItem.pkg that is contained in the .dmg file. Instructions here:

http://dev.mysql.com/doc/refman/5.1/en/macosx-installation-startupitem.html

Start mysql server with this command:
```bash
sudo /Library/StartupItems/MySQLCOM/MySQLCOM start
````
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
Logout with `CTRL+D`


Also:
* Copy tools/ripedb.cnf to /etc/mysql/conf.d and restart mysql.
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

[Continue to Development](https://github.com/RIPE-NCC/whois/wiki/Development)