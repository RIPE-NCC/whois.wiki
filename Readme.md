## Introduction

Introduction

## Components

This application contains the following components:

* Whois Query
* * command line query
* * full text search

- Whois Update

- Whois NRTM

- Scheduled Jobs
-- database split files (daily)
-- free text search
-- logfile indexer
-- GRS Mirror importer
-- ACL permanent blocks
-- Unref cleanup

- Embedded Jetty application server
-- Whois Internal API (Bans, Limits, ..)
-- Whois REST API ( CRUD, ...)

- Properties file

- Tests
-- unit tests: written in Java, under src/test/java within each component.
-- integration tests: functional tests, written in Java, within each component.
-- End to end tests: functional tests, written in Groovy, under whois-endtoend.

- One Shot
-- utility classes which are run once (e.g. to apply a data fix), under whois-oneshot component.

## Getting Started

- please refer to the Getting Started guide here: * [Getting Started](https://github.com/RIPE-NCC/whois/wiki/Getting-Started)
