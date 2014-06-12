Lists all versions of RIPE Database object, including the date and operation for each version.

#### Resources

* `http://rest.db.ripe.net`
* `https://rest.db.ripe.net`
* `http://rest-test.db.ripe.net`
* `https://rest-test.db.ripe.net`

#### Method: GET

#### URI Format: /{source}/{objecttype}/{key}/versions

#### URI Parameters
|name|description|
|----|-----------|
|key|Requested RPSL Object primary key|
	
#### Response Body

A [WhoisResource](WHOIS REST API WhoisResources) containing information about updates for the requested object or the error message in case of Bad request (see [GET](WHOIS-REST-API-Lookup)).

#### Status Codes
|code|description|
|----|-----------|
|200|Success (object found)|
|400|Illegal input - incorrect key syntax|
|404|Object not found|

### Examples

Example Request:
```
curl 'http://rest-test.db.ripe.net/TEST/aut-num/AS102/versions'
```

Example XML response:
```xml
<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<whois-resources>
<versions type="aut-num" key="AS102">
    <source id="TEST"/>
    <version deleted="2013-06-27 13:22"/>
    <version>
        <revision>1</revision>
        <date>2013-06-27 13:22</date>
        <operation>ADD/UPD</operation>
    </version>
    <version>
        <revision>2</revision>
        <date>2013-06-27 13:22</date>
        <operation>ADD/UPD</operation>
    </version>
</versions>
<terms-and-conditions xlink:type="locator" xlink:href="http://www.ripe.net/db/support/db-terms-conditions.pdf"/>
</whois-resources>
```

Example JSON response:
```json
{
  "versions": {
    "source": {
      "id": "TEST"
    },
    "type": "aut-num",
    "key": "AS102",
    "version": [
      {
        "deleted": null,
        "revision": 1,
        "date": "2013-06-27 13:22",
        "operation": "ADD/UPD"
      },
      {
        "deleted": null,
        "revision": 2,
        "date": "2013-06-27 13:22",
        "operation": "ADD/UPD"
      }
    ]
  },
  "terms-and-conditions" : {
    "xlink:type" : "locator",
    "xlink:href" : "http://www.ripe.net/db/support/db-terms-conditions.pdf"
  }
}
```