The lookup service returns a single object specified by the source, object type and primary-key arguments.

### Resources

* `http://rest.db.ripe.net/lookup`
* `https://rest.db.ripe.net/lookup`
* `http://rest-test.db.ripe.net/lookup`
* `https://rest-test.db.ripe.net/lookup`

### URI Format: /lookup/{source}/{objectType}/{key}

### URI Parameters
|name|description|
|----|-----------|
|source|Source name (RIPE, TEST or GRS source name).|
|objectType|Object type of given object.|	
|key|Primary key of the given object.|	

### Response Body

* element: `whois-resources`
* media types: `application/xml`, `text/json`, `text/xml`, `application/json`

Returns the lookup result.

### Status Codes
|code|description|
|----|-----------|
|200|Object found for the specified key|
|404|The query didn't return any valid object|

## Examples

Example request:
```
http://rest.db.ripe.net/lookup/ripe/mntner/RIPE-DBM-MNT
```

Example XML response:
```xml
<?xml version="1.0" encoding="UTF-8" standalone="no" ?>
<whois-resources service="lookup" xsi:noNamespaceSchemaLocation="http://rest.db.ripe.net/api-doc/whois-resources.xsd"
                 xmlns:xlink="http://www.w3.org/1999/xlink" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance">
    <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/lookup/ripe/mntner/RIPE-DBM-MNT"/>
    <objects>
        <object type="mntner">
            <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/lookup/ripe/mntner/RIPE-DBM-MNT"/>
            <source id="ripe"/>
            <primary-key>
                <attribute name="mntner" value="RIPE-DBM-MNT"/>
            </primary-key>
            <attributes>
                <attribute name="mntner" value="RIPE-DBM-MNT"/>
                <attribute name="descr" value="Mntner for RIPE DBM objects."/>
                <attribute name="admin-c" value="RD132-RIPE" referenced-type="person-role">
                    <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/lookup/ripe/person-role/RD132-RIPE"/>
                </attribute>
                <attribute name="tech-c" value="RD132-RIPE" referenced-type="person-role">
                    <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/lookup/ripe/person-role/RD132-RIPE"/>
                </attribute>
                <attribute name="org" value="ORG-NCC1-RIPE" referenced-type="organisation">
                    <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/lookup/ripe/organisation/ORG-NCC1-RIPE"/>
                </attribute>
                <attribute name="auth" value="PGPKEY-1290F9D2" referenced-type="key-cert">
                    <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/lookup/ripe/key-cert/PGPKEY-1290F9D2"/>
                </attribute>
                <attribute name="auth" value="MD5-PW" comment="Filtered"/>
                <attribute name="mnt-by" value="RIPE-DBM-MNT" referenced-type="mntner">
                    <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/lookup/ripe/mntner/RIPE-DBM-MNT"/>
                </attribute>
                <attribute name="changed" value="hostmaster@ripe.net 20050830"/>
                <attribute name="source" value="RIPE" comment="Filtered"/>
            </attributes>
        </object>
    </objects>
</whois-resources>
```

Example JSON response:
```json
{
    "whois-resources": {
        "objects": {
            "object": {
                "type": "mntner",
                "link": {
                    "xlink:type": "locator",
                    "xlink:href": "http://rest.db.ripe.net/lookup/ripe/mntner/RIPE-DBM-MNT"
                },
                "source": {
                    "id": "ripe"
                },
                "primary-key": {
                    "attribute": [
                        {
                            "name": "mntner",
                            "value": "RIPE-DBM-MNT"
                        }
                    ]
                },
                "attributes": {
                    "attribute": [
                        {
                            "name": "mntner",
                            "value": "RIPE-DBM-MNT"
                        },
                        {
                            "name": "descr",
                            "value": "Mntner for RIPE DBM objects."
                        },
                        {
                            "link": {
                                "xlink:type": "locator",
                                "xlink:href": "http://rest.db.ripe.net/lookup/ripe/person-role/RD132-RIPE"
                            },
                            "name": "admin-c",
                            "value": "RD132-RIPE",
                            "referenced-type": "person-role"
                        },
                        {
                            "link": {
                                "xlink:type": "locator",
                                "xlink:href": "http://rest.db.ripe.net/lookup/ripe/person-role/RD132-RIPE"
                            },
                            "name": "tech-c",
                            "value": "RD132-RIPE",
                            "referenced-type": "person-role"
                        },
                        {
                            "link": {
                                "xlink:type": "locator",
                                "xlink:href": "http://rest.db.ripe.net/lookup/ripe/organisation/ORG-NCC1-RIPE"
                            },
                            "name": "organisation",
                            "value": "ORG-NCC1-RIPE",
                            "referenced-type": "organisation"
                        },
                        {
                            "link": {
                                "xlink:type": "locator",
                                "xlink:href": "http://rest.db.ripe.net/lookup/ripe/key-cert/PGPKEY-1290F9D2"
                            },
                            "name": "auth",
                            "value": "PGPKEY-1290F9D2",
                            "referenced-type": "key-cert"
                        },
                        {
                            "name": "auth",
                            "value": "MD5-PW",
                            "comment": "Filtered"
                        },
                        {
                            "link": {
                                "xlink:type": "locator",
                                "xlink:href": "http://rest.db.ripe.net/lookup/ripe/mntner/OWNER-MNT"
                            },
                            "name": "mnt-by",
                            "value": "RIPE-DBM-MNT",
                            "referenced-type": "mntner"
                        },
                        {
                            "name": "changed",
                            "value": "hostmaster@ripe.net 20050830"
                        }
                        {
                            "name": "source",
                            "value": "RIPE",
                            "comment": "Filtered"
                        }
                    ]
                }
            }
        }
    }
}
```