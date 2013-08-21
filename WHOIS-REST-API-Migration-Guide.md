### Introduction

This guide is intended to assist Application Developers to migrate from the old beta REST API.

Generally, it is not good to change an API once it is fully in production. But the API was released as a beta service and this is the first full review since the original development. The new version will be a stable, full production service, based on experience from the beta service and feedback from users.

As there are some changes, the new implementation will be deployed and running in parallel to the old one, to allow time to verify your software against the new release. *The old service is now deprecated and will be dropped in a future release*. 

The old (beta) REST API service is available at: http://apps.db.ripe.net/whois/

The new service is accessible at:

* http(s)://rest.db.ripe.net/ is the base URL for the live database for both queries and updates
* http(s)://rest-test.db.ripe.net/ is the base URL for TEST DB for both queries and updates

### Changes

* CRUD commands /(create|update|modify|delete) do not require a source parameter on the URI, for example:
```
https://rest.db.ripe.net/create?password=...
https://rest.db.ripe.net/modify/mntner/OWNER-MNT
https://rest.db.ripe.net/update/mntner/OWNER-MNT
https://rest.db.ripe.net/delete/person/PP1-RIPE
```
* CRUD services (create, modify, update, delete) are only available with https:// - using http:// will result in 404
```
https://rest.db.ripe.net/
https://rest-test.db.ripe.net/
```
* The lookup service (/lookup) still requires a source URI parameter, for example:
```
curl http://rest.db.ripe.net/lookup/ripe/aardvark-mnt
```
* The search service (/search) still requires a source query parameter, for example:
```
curl "http://rest.db.ripe.net/search?source=ripe&query-string=aardvark-mnt"
```
* lookup commands /(version|versions) do not require a source parameter, for example:
```
curl http://rest.db.ripe.net/versions/aardvark-mnt
curl http://rest.db.ripe.net/version/1/aardvark-mnt
```
* /grs-search and /grs-lookup have been dropped; use /search and /lookup instead, for example:
```
http://rest.db.ripe.net/lookup/ripe-grs/aardvark-mnt
http://rest.db.ripe.net/search?source=RIPE-GRS&query-string=aardvark-mnt
```
* /search supports filtering by tags, for example
```
http://rest.db.ripe.net/search?source=ripe&query-string=193.0.0.0/21&include-tag=RIPE-USER-RESOURCE
http://rest.db.ripe.net/search?source=ripe&query-string=193.0.0.0/21&exclude-tag=RIPE-TEST
```
* long query option flags are supported in /search , for example:
```
curl "http://rest.db.ripe.net/search?source=ripe&query-string=aardvark-mnt&flags=no-filtering"
```
* any unknown URL will return a 404 error (previously, the response was a 301 redirect to www.ripe.net), for example:
```
http://rest.db.ripe.net/unknown
```
* JSON is handled in both response and request
    * A JSON response from a lookup can then be modified and used in an update or modify operation.
* The "whois-resources" root element is no longer included in the JSON response. The new format is:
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

Please use http://rest-test.db.ripe.net/ for testing. This server uses the TEST database, and is functionally identical to production.

Use the following examples for testing your client implementation.

#### Create

* Create a new object (XML)
    * POST method
    * request URL: https://rest-test.db.ripe.net/create?password=emptypassword
    * request header: "Content-Type: application/xml"
    * request body:
```xml
<?xml version="1.0" encoding="UTF-8" standalone="no"?>
<whois-resources>
    <objects>
        <object type="person">
            <source id="TEST"/>
            <attributes>
                <attribute name="person" value="Pauleth Palthen"/>
                <attribute name="address" value="Singel 258"/>
                <attribute name="phone" value="+31-1234567890"/>
                <attribute name="e-mail" value="noreply@ripe.net"/>
                <attribute name="mnt-by" value="TEST-DBM-MNT"/>
                <attribute name="nic-hdl" value="AUTO-1"/>
                <attribute name="changed" value="test@ripe.net 20101228"/>
                <attribute name="source" value="TEST"/>
            </attributes>
        </object>
    </objects>
</whois-resources>
```
Expect a 200 response status code.

* Create a new object (JSON)
    * POST method
    * request URL: https://rest-test.db.ripe.net/create?password=emptypassword
    * request header: "Content-Type: application/json"
    * request body:
```json
{
"objects" : {
    "object" : [ {
      "source" : {
        "id" : "test"
      },
      "attributes" : {
        "attribute" : [
          {"name":"person", "value":"Pauleth Palthen"},
          {"name":"address", "value":"Singel 258"},
          {"name":"phone", "value":"+31-1234567890"},
          {"name":"e-mail", "value":"noreply@ripe.net"},
          {"name":"mnt-by", "value":"TEST-DBM-MNT"},
          {"name":"nic-hdl", "value":"AUTO-1"},
          {"name":"changed", "value":"test@ripe.net 20120101"},
          {"name":"source", "value":"TEST"}
      ] }
   }]
 }
}
```

### Reference Documentation

The new REST API is documented on the project wiki at: https://github.com/RIPE-NCC/whois/wiki/WHOIS-REST-API