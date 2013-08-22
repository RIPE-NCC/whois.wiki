### Introduction

This guide is intended to assist Application Developers to migrate from the old beta REST API.

Generally, it is not good to change an API once it is fully in production. But the API was released as a beta service and this is the first full review since the original development. The new version will be a stable, full production service, based on experience from the beta service and feedback from users.

As there are some changes, the new implementation will be deployed and running in parallel to the old one, to allow time to verify your software against the new release. *The old service is now deprecated and will be dropped in a future release*. 

The old (beta) REST API service remains available at: `http://apps.db.ripe.net/whois/`

The new service is accessible at:

* `http(s)://rest.db.ripe.net/` is the base URL for the live database for both queries and updates
* `http(s)://rest-test.db.ripe.net/` is the base URL for TEST DB for both queries and updates

### Changes

* CRUD commands `/create`, `/update`, `/modify` and `/delete` always operate on the `RIPE` or `TEST` source, so they do not require a source parameter on the URI. For example:

```
https://rest.db.ripe.net/create?password=...
https://rest.db.ripe.net/modify/mntner/OWNER-MNT
https://rest.db.ripe.net/update/mntner/OWNER-MNT
https://rest.db.ripe.net/delete/person/PP1-RIPE
```

* CRUD services (create, modify, update, delete) are only available with https:// - using http:// will result in a 404 error code

```
https://rest.db.ripe.net/
https://rest-test.db.ripe.net/
```

* The lookup service `/lookup` still requires a source URI parameter, for example:

```
curl http://rest.db.ripe.net/lookup/ripe/mntner/aardvark-mnt
```

* The search service `/search` defaults to `RIPE` or `TEST` source. For example:

```
http://rest.db.ripe.net/search?query-string=aardvark-mnt
```

* lookup commands `/version` and `/versions` do not require a source parameter, for example:

```
http://rest.db.ripe.net/versions/aardvark-mnt
http://rest.db.ripe.net/version/1/aardvark-mnt
```

* `/grs-search` and `/grs-lookup` have been dropped; use `/search` and `/lookup` instead, for example:

```
http://rest.db.ripe.net/lookup/arin-grs/aardvark-mnt
http://rest.db.ripe.net/search?source=APNIC-GRS&query-string=aardvark-mnt
```

* `/search` supports filtering by tags, for example

```
http://rest.db.ripe.net/search?source=ripe&query-string=193.0.0.0/21&include-tag=RIPE-USER-RESOURCE
http://rest.db.ripe.net/search?source=ripe&query-string=193.0.0.0/21&exclude-tag=RIPE-TEST
```

* long query option flags are supported in `/search`, for example:

```
curl "http://rest.db.ripe.net/search?source=ripe&query-string=aardvark-mnt&flags=no-filtering"
```

* any unknown URL will return a `404` error code (previously, the response was a `301` redirect to `www.ripe.net`), for example:

```
http://rest.db.ripe.net/unknown
```

* JSON is handled in both response and request
    * A JSON response from a lookup can then be modified and used in an update or modify operation.

* The `whois-resources` root element is no longer included in the JSON response. The new format is:

```json
{
  "objects": {
    "object": [
      { ...
      } ]
  }
}
```

### Testing

Please use `http://rest-test.db.ripe.net/` for testing. This server uses the TEST database, and is functionally identical to production. The TEST database is reset nightly.

### Client implementation test

Use the following examples for testing your client implementation. (These tests are intended to be run sequentially.)

#### Create

* Create a new object  
    * Use the an example request on [WHOIS-REST-API-create](WHOIS-REST-API-create#examples) 
    * Change the _source_ attribute to TEST
    * Change the _mntner_ attribute to TEST-DBM-MNT
    * POST HTTP method
    * Request URL: https://rest-test.db.ripe.net/create?password=emptypassword
    * Request header: "Content-Type: application/xml" for an XML response
    * Request header: "Content-Type: application/json" for a JSON response
    * Expect a 200 response status code and the full object as payload.

#### Modify

* Modify an existing object
    * Create an object following instructions above. Take note of the generated NIC-HDL attribute in the response.
    * Then, for example, add _remarks_ attributes to your object as described [here](WHOIS-REST-API-Modify#add-new-attributes)
    * PUT HTTP method
    * Request URL: https://rest-test.db.ripe.net/modify/person/NIC-HDL?password=emptypassword, substitute 'NIC-HDL' for the generated one
    * Request header: "Content-Type: application/xml"
    * Expect a 204 response status code.

#### Update

* Update an existing object
    * Remove the _remarks_ attributes from your object, or add some if there aren't any
    * PUT HTTP method
    * Request URL: https://rest-test.db.ripe.net/update/person/NIC-HDL?password=emptypassword
    * Request header: "Content-Type: application/xml" for an XML response
    * Request header: "Content-Type: application/json" for a JSON response
    * Expect a 200 response status code.
    * More information [here](WHOIS-REST-API-Update#examples)

#### Lookup

* View an existing object
    * Request URL https://rest-test.db.ripe.net/lookup/test/person/NIC-HDL. See [documentation](WHOIS-REST-API-Lookup) for more information.
    * GET HTTP method
    * Request header: "Content-Type: application/xml" for an XML response
    * Request header: "Content-Type: application/json" for a JSON response
    * Expect a 200 response status code and the full object as payload.

#### Search

* Search for an object
    * Request URL https://rest-test.db.ripe.net/search?query-string=NIC-HDL&source=test
    * GET HTTP method
    * Request header: "Content-Type: application/xml" for an XML response
    * Request header: "Content-Type: application/json" for a JSON response
    * Expect a 200 response status code and the full object as payload
    * More example searches [here](WHOIS-REST-API-Search#examples)

#### Versions
* See when an object was created/updated
    * Use URL https://rest-test.db.ripe.net/versions/test/NIC-HDL
    * GET HTTP method
    * Request header: "Content-Type: application/xml" for an XML response
    * Request header: "Content-Type: application/json" for a JSON response
    * Expect a 200 response status code and the payload as described [here](WHOIS-REST-API-Versions#examples).

#### Version 
* View a particular version of an object
    * Request URL https://rest-test.db.ripe.net/version/TEST/1/NIC-HDL
    * GET HTTP method
    * Request header: "Content-Type: application/xml" for an XML response
    * Request header: "Content-Type: application/json" for a JSON response
    * Expect a 200 response status code and the full object as payload.
    * More information [here](WHOIS-REST-API-Version)  

#### Delete

* Delete an object
    * Request URL https://rest-test.db.ripe.net/delete/test/person/NIC-HDL?password=emptypassword
    * DELETE HTTP method
    * Expect a 204 response status code
    * More information [here](WHOIS-REST-API-Delete)



### Reference Documentation

The new REST API is documented on the project wiki at: https://github.com/RIPE-NCC/whois/wiki/WHOIS-REST-API