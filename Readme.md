## Introduction

Introduction

## Components

This application contains the following components:

* Whois Query
 * command line query
 * full text search

* Whois Update

* Whois NRTM

* Scheduled Jobs
 * database split files (daily)
 * free text search
 * logfile indexer
 * GRS Mirror importer
 * ACL permanent blocks
 * Unref cleanup 

* Embedded Jetty application server
 * Whois Internal API (Manage Bans, Limits, Mirrors, Proxies)
 * Whois REST API
  * Syncupdates
  * Create / Read / Update / Delete operations on RPSL objects in the RIPE and TEST databases.
  * Geolocation (beta)
  * Sources
  * Templates
  * Metadata

* Properties file
 * TODO: explain how the properties file is organised.


* Tests
    - unit tests: written in Java, under src/test/java within each component.
        * These tests are run by default during a normal build (mvn clean install).
    - integration tests: functional tests, written in Java, within each component.
        * These tests are run by Maven using the command: mvn clean install -Pall
    - End to end tests: functional tests, written in Groovy, under whois-endtoend.
        * These tests are run by Maven using the command: mvn clean install -Pendtoend

* One Shot
 * utility classes which are run once (e.g. to apply a data fix), under whois-oneshot component.

## Getting Started

- please refer to the [Getting Started](https://github.com/RIPE-NCC/whois/wiki/Getting-Started) page.
