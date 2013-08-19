Lists all versions of an RPSL object (including the date and operation for each version).

### Resources

* `http://rest.db.ripe.net/versions`
* `https://rest.db.ripe.net/versions`
* `http://rest-test.db.ripe.net/versions`
* `https://rest-test.db.ripe.net/versions`

### URI Format: /versions/{key}

### URI Parameters
|name|description|
|----|-----------|
|key|Requested RPSL Object primary key|
	
### Response Body

* element: `whois-resources`
* media types: `application/xml`, `text/json`, `text/xml`, `application/json`

Returns all updates for the given RPSL object.

### Status Codes
|code|description|
|----|-----------|
|200|Success (object found)|
|400|Illegal input - incorrect key syntax|
|404|Object not found|

## Examples

Example Request:
```
curl http://rest.db.ripe.net/versions/TEST/AS102
```

Example XML response:
```xml
<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<whois-resources xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xsi:noNamespaceSchemaLocation="http://rest.db.ripe.net/api-doc/whois-resources.xsd">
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
</whois-resources>
```

Example JSON response:
```json
{
  "whois-resources": {
    "versions": {
      "source": {
        "id": "TEST"
      },
      "type": "aut-num",
      "key": "AS102",
      "version": [
        {
          "deleted": "2013-06-27 14:02"
        },
        {
          "deleted": null,
          "revision": 1,
          "date": "2013-06-27 14:02",
          "operation": "ADD\/UPD"
        },
        {
          "deleted": null,
          "revision": 2,
          "date": "2013-06-27 14:02",
          "operation": "ADD\/UPD"
        }
      ]
    }
  }
}
```