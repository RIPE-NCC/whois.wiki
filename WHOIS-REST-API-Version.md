Show a specific version of an RPSL object.

### Resources

* `http://rest.db.ripe.net/version`
* `https://rest.db.ripe.net/version`
* `http://rest-test.db.ripe.net/version`
* `https://rest-test.db.ripe.net/version`

### URI Format: /version/{version}/{key}

### URI Parameters
|name|description|
|----|-----------|
|version|Object version|
|key|RPSL object key|
	
### Response Body

* element: `whois-resources`
* media types: `application/xml`, `text/json`, `text/xml`, `application/json`

### Status Codes
|code|description|
|----|-----------|
|200|Version was found|
|400|Bad request - invalid key or version|
|404|Requested object version not found|

## Examples

```
curl https://rest.db.ripe.net/version/TEST/2/AS102
```

Example XML response:
```xml
<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<whois-resources xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xmlns:xlink="http://www.w3.org/1999/xlink" xsi:noNamespaceSchemaLocation="http://rest.db.ripe.net/api-doc/whois-resources.xsd">
    <objects>
        <object type="aut-num" version="1">
            <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/lookup/test/aut-num/AS102"/>
            <source id="test"/>
            <primary-key>
                <attribute name="aut-num" value="AS102"/>
            </primary-key>
            <attributes>
                <attribute name="aut-num" value="AS102"/>
                <attribute name="as-name" value="End-User-2"/>
                <attribute name="descr" value="description"/>
                <attribute name="admin-c" value="TP1-TEST" referenced-type="person-role">
                    <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/lookup/test/person-role/TP1-TEST"/>
                </attribute>
                <attribute name="tech-c" value="TP1-TEST" referenced-type="person-role">
                    <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/lookup/test/person-role/TP1-TEST"/>
                </attribute>
                <attribute name="mnt-by" value="OWNER-MNT" referenced-type="mntner">
                    <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/lookup/test/mntner/OWNER-MNT"/>
                </attribute>
                <attribute name="source" value="TEST"/>
            </attributes>
        </object>
    </objects>
</whois-resources>
```

Example JSON response:
```json
{
    "whois-resources" : {
        "objects" : {
            "object" : [ {
                "type" : "aut-num",
                "link" : {
                    "xlink:type" : "locator",
                    "xlink:href" : "http://rest.db.ripe.net/lookup/test/aut-num/AS102"
                },
                version" : 1,
                "source" : {
                    "id" : "test"
                },
                "primary-key" : {
                    "attribute" : [ {
                        "name" : "aut-num",
                        "value" : "AS102"
                    } ]
                },
                "attributes" : {
                    "attribute" : [ {
                        "name" : "aut-num",
                        "value" : "AS102"
                    }, {
                        "name" : "as-name",
                        "value" : "End-User-2"
                    }, {
                        "name" : "descr",
                        "value" : "description"
                    }, {
                        "link" : {
                            "xlink:type" : "locator", "xlink:href" : "http://rest.db.ripe.net/lookup/test/person-role/TP1-TEST"
                        },
                        "name" : "admin-c",
                        "value" : "TP1-TEST",
                        "referenced-type" : "person-role"
                    }, {
                        "link" : {
                            "xlink:type" : "locator", "xlink:href" : "http://rest.db.ripe.net/lookup/test/person-role/TP1-TEST"
                        } ,
                        "name" : "tech-c",
                        "value" : "TP1-TEST",
                        "referenced-type" : "person-role"
                    } , {
                        "link" : {
                            "xlink:type" : "locator", "xlink:href" : "http://rest.db.ripe.net/lookup/test/mntner/OWNER-MNT"
                        },
                        "name" : "mnt-by",
                        "value" : "OWNER-MNT",
                        "referenced-type" : "mntner"
                    }, {
                        "name" : "source",
                        "value" : "TEST"
                    } ]
                }
            } ]
        }
    }
}
```
