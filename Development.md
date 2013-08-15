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

(performing a release updates version in pom.xml, commits+pushes to git, tried to push artifacts to repo, etc..., whereas making a release will simply make a shaded jar using the current version in pom.xml, nothing else)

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