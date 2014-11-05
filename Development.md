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

To make a release: `mvn clean install -Prelease`

To perform a release: `mvn clean release:prepare release:perform -Prelease`

Performing a release updates version in pom.xml, commits+pushes to git, tried to push artifacts to repo, etc..., whereas making a release will simply make a shaded jar using the current version in pom.xml, nothing else.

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

### Importing multiple maven sub-projects under one project
Unlike other IDEs, in IntelliJ you can have only one project. However, you can import multiple projects as modules. If you want to import the whois project with its modules and also another maven project, e.g. whois-related follow the steps:   
* From the terminal use mvn clean install to build both projects.
* Create a new Java project (e.g. root-project) in IntelliJ using the suggested options from the wizard. 
* Select Import module, and navigate to whois project pom.
* Check the option to import recursively maven projects.
* Select root-project from the project explorer and repeat step 3 and 4 to import the whois-related project.

### Upgrading IntelliJ
If you upgrade to a newer version of IntelliJ, it will ask you to upgrade your old projects as well.

If there are problems in the project just remove the IntelliJ files and re-import the projects:
* Quit IntelliJ
* Go to the projects folder
* Delete ".idea" folders and "*.iml" files
* Re-import the projects as described above. 

If you want to delete all your IntelliJ project files you can use the following commands:
```bash
find . -iname '*.iml' -print0 | xargs -0 rm
find . -type d -name '.idea' -print0 | xargs -0 rm -rf
````

### Suggested IntelliJ IDE Preferences

* Appearance -> Show tool window bars \[on\]
* Project Settings -> Compiler -> Compile independent modules in parallel \[off\] (to prevent "Internal AspectJ compiler error")
* Editor -> General -> Strip spaces on save (All)
