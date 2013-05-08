## Introduction

This repository contains a complete implementation of the Whois query, nrtm and update servers.

This new software is able to scale the RIPE Database to meet the expanding requirements of the members, the RIPE community and the RIPE NCC. It will also improve our response times on bug fixes, changes and major feature requests. With near complete unit test coverage of the code, higher level integration tests and extensive end to end 'use case' testing we have greatly improved the maintainability and reliability of the entire RIPE Database infrastructure.

On our website, we are publishing software release notes that are updated for each new release. These can be found here: http://www.ripe.net/data-tools/db/release-notes

We have published an article on RIPE Labs with details about the features in the new system: https://labs.ripe.net/ripe-database/changes-to-the-processing-of-ripe-database-updates

As always, you can contact <ripe-dbm@ripe.net> for any issues, feature requests or suggestions.

## Components

This application contains the following components:

* Whois Query
 * command line query interface
 * full text search (HTTP)

* Whois Update
 * via mailupdates, syncupdates, or REST API. 

* Whois NRTM

* Scheduled Jobs
 * database split files (daily)
 * free text search (incremental update)
 * logfile indexer
 * GRS Mirror importer
 * ACL permanent blocks
 * Unreferenced object cleanup 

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
  * Located in the application root directory, must be customised for the environment.

* Tests
    - **unit tests**: written in Java, under src/test/java within each component.
        * These tests are run by default during a normal build (_mvn clean install_).
    - **integration tests**: functional tests, written in Java, within each component.
        * These tests are run by Maven using the command: _mvn clean install -Pall_
    - **End to end tests**: functional tests, written in Groovy, under whois-endtoend.
        * These tests are run by Maven using the command: _mvn clean install -Pendtoend_

* One Shot
 * utility classes which are run once (e.g. to apply a data fix), under the whois-oneshot component.

## Getting Started

- please refer to the [Getting Started](https://github.com/RIPE-NCC/whois/wiki/Getting-Started) page.