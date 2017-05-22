Show a specific version of a RIPE Database object.

#### Resources

* `http://rest.db.ripe.net`
* `https://rest.db.ripe.net`
* `http://rest-test.db.ripe.net`
* `https://rest-test.db.ripe.net`

#### Method: GET

#### URI Format: /{source}/{objecttype}/{key}/version/{versionnumber}

#### URI Parameters
|name|description|
|----|-----------|
|source|RIPE or TEST|
|objecttype|Object type|
|key|RPSL object key|
|version|Object version|
	
#### Response Body

A [WhoisResource](WHOIS-REST-API-WhoisResources) containing the requested version of the object or the error message in case of Bad request (see [GET](WHOIS-REST-API-Lookup)).


#### Status Codes
|code|description|
|----|-----------|
|200|Version was found|
|400|Bad request - invalid source, key or version|
|404|Requested object version not found|

#### Examples

```
curl 'https://rest-test.db.ripe.net/TEST/aut-num/AS102/versions/2'
```

Example XML response:
```xml
<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<whois-resources xmlns:xlink="http://www.w3.org/1999/xlink">
    <objects>
        <object type="aut-num" version="1">
            <link xlink:type="locator" xlink:href="http://rest-test.db.ripe.net/lookup/test/aut-num/AS102"/>
            <source id="test"/>
            <primary-key>
                <attribute name="aut-num" value="AS102"/>
            </primary-key>
            <attributes>
                <attribute name="aut-num" value="AS102"/>
                <attribute name="as-name" value="End-User-2"/>
                <attribute name="descr" value="description"/>
                <attribute name="admin-c" value="TP1-TEST" referenced-type="person">
                    <link xlink:type="locator" xlink:href="http://rest-test.db.ripe.net/test/person/TP1-TEST"/>
                </attribute>
                <attribute name="tech-c" value="TP1-TEST" referenced-type="person">
                    <link xlink:type="locator" xlink:href="http://rest-test.db.ripe.net/test/person/TP1-TEST"/>
                </attribute>
                <attribute name="mnt-by" value="OWNER-MNT" referenced-type="mntner">
                    <link xlink:type="locator" xlink:href="http://rest-test.db.ripe.net/test/mntner/OWNER-MNT"/>
                </attribute>
                <attribute name="source" value="TEST"/>
            </attributes>
        </object>
    </objects>
    <terms-and-conditions xlink:type="locator" xlink:href="http://www.ripe.net/db/support/db-terms-conditions.pdf"/>
</whois-resources>
```

Example JSON response:
```json
{
  "objects": {
    "object": [
      {
        "type": "aut-num",
        "link": {
          "xlink:type": "locator",
          "xlink:href": "http://rest-test.db.ripe.net/test/aut-num/AS102"
        },
        "version": 1,
        "source": {
          "id": "test"
        },
        "primary-key": {
          "attribute": [
            {
              "name": "aut-num",
              "value": "AS102"
            }
          ]
        },
        "attributes": {
          "attribute": [
            {
              "name": "aut-num",
              "value": "AS102"
            },
            {
              "name": "as-name",
              "value": "End-User-2"
            },
            {
              "name": "descr",
              "value": "description"
            },
            {
              "link": {
                "xlink:type": "locator",
                "xlink:href": "http://rest-test.db.ripe.net/test/person/TP1-TEST"
              },
              "name": "admin-c",
              "value": "TP1-TEST",
              "referenced-type": "person"
            },
            {
              "link": {
                "xlink:type": "locator",
                "xlink:href": "http://rest-test.db.ripe.net/test/person/TP1-TEST"
              },
              "name": "tech-c",
              "value": "TP1-TEST",
              "referenced-type": "person"
            },
            {
              "link": {
                "xlink:type": "locator",
                "xlink:href": "http://rest-test.db.ripe.net/test/mntner/OWNER-MNT"
              },
              "name": "mnt-by",
              "value": "OWNER-MNT",
              "referenced-type": "mntner"
            },
            {
              "name": "source",
              "value": "TEST"
            }
          ]
        }
      }
    ]
  }, 
  "terms-and-conditions": {
    "xlink:type": "locator",
    "xlink:href": "http://www.ripe.net/db/support/db-terms-conditions.pdf"
  }
}
```