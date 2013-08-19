The search interface resembles a standard Whois client query with the extra features of multi-registry client, multiple response styles that can be selected via content negotiation and with an extensible URL parameters schema.

Query using multiple sources: It is possible to specify multiple sources for the same request. This will execute the request on all the specified sources. Queries are executed on the online Whois servers, not on mirrored data, so they return live objects directly from the trusted sources. In case of system exception on any of the sources the client will get an appropriate error code in response.

Query flags: it is possible to include query flags as parameters. Further documentation on the standard Whois Database Query flags can be found on the [RIPE Whois Database Query Reference Manual](http://www.ripe.net/data-tools/support/documentation/ripe-database-query-reference-manual).

### Resources

* `http://rest.db.ripe.net/search`
* `https://rest.db.ripe.net/search`
* `http://rest-test.db.ripe.net/search`
* `https://rest-test.db.ripe.net/search`

### URI Format: /search?source={source}&query-string={query-string}...

### URI Parameters

None.

### Query Parameters
|name|description|
|----|-----------|
|source|Mandatory. RIPE, TEST or GRS source name. It's possible to specify multiple sources (one source per parameter). |
|query-string|Mandatory.|
|inverse-attribute|If specified the query is an inverse lookup on the given attribute, if not specified the query is a direct lookup search.|
|include-tag|Only show RPSL objects with given tags. Can be multiple.|
|exclude-tag|Only show RPSL objects that do not have given tags. Can be multiple.|
|type-filter|If specified the results will be filtered by object-type, multiple type-filters can be specified.|
|flags|Optional query-flags. Use separate flags parameters for each option (see examples)|

### Response Body

* element: `whois-resources`
* media types: `application/xml`, `text/json`, `text/xml`, `application/json`

Returns the query result.

### Status Codes
|code|description|
|----|-----------|
|200|Search successful|
|400|Illegal input - incorrect value in one or more of the parameters|
|404|No object(s) found|

## Examples

* Valid inverse lookup query on an org value, filtering by inetnum:
```
http://rest.db.ripe.net/search?inverse-attribute=org&type-filter=inetnum&source=ripe&query-string=ORG-NCC1-RIPE
```
* Search for objects of type organisation on the same query-string and specifying a preference for non recursion:
```
http://rest.db.ripe.net/search?inverse-attribute=org&flags=no-referenced&type-filter=inetnum&source=ripe&query-string=ORG-NCC1-RIPE
```
* A search on multiple sources:
```
http://rest.db.ripe.net/search?source=ripe&source=apnic&flags=no-referenced&flags=no-irt&query-string=MAINT-APNIC-AP
```
* A search on multiple sources and multiple type-filters:
```
http://rest.db.ripe.net/search?source=ripe&source=apnic&query-string=google&type-filter=person&type-filter=organisation
```
* A search using multiple flags:
```
http://rest.db.ripe.net/search?source=ripe&query-string=aardvark-mnt&flags=no-filtering&flags=brief&flags=no-referenced
```

Example XML response:
```xml
<?xml version='1.0' encoding='UTF-8'?>
<whois-resources>
    <parameters xmlns:xlink="http://www.w3.org/1999/xlink">
        <inverse-lookup/>
        <type-filters/>
        <flags>
            <flag value="B"/>
        </flags>
        <query-strings>
            <query-string value="AS102"/>
        </query-strings>
        <sources>
            <source id="TEST"/>
        </sources>
    </parameters>
    <objects>
        <object xmlns:xlink="http://www.w3.org/1999/xlink" type="aut-num">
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
            <tags/>
        </object>
    </objects>
</whois-resources>
```

Example JSON response:
```json
{"whois-resources": {
    "parameters": {
        "inverse-lookup": {
            "inverse-attribute": []
        },
        "type-filters": {
            "type-filter": []
        },
        "flags": {
            "flag": [
                {
                    "value": "B"
                }
            ]
        },
        "query-strings": {
            "query-string": [
                {
                    "value": "AS102"
                }
            ]
        },
        "sources": {
            "source": [
                {
                    "id": "TEST"
                }
            ]
        }
    },
    "objects": {
        "object": {
            "type": "aut-num",
            "link": {
                "xlink:type": "locator",
                "xlink:href": "http://rest.db.ripe.net/lookup/test/aut-num/AS102"
            },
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
                            "xlink:href": "http://rest.db.ripe.net/lookup/test/person-role/TP1-TEST"
                        },
                        "name": "admin-c",
                        "value": "TP1-TEST",
                        "referenced-type": "person-role"
                    },
                    {
                        "link": {
                            "xlink:type": "locator",
                            "xlink:href": "http://rest.db.ripe.net/lookup/test/person-role/TP1-TEST"
                        },
                        "name": "tech-c",
                        "value": "TP1-TEST",
                        "referenced-type": "person-role"
                    },
                    {
                        "link": {
                            "xlink:type": "locator",
                            "xlink:href": "http://rest.db.ripe.net/lookup/test/mntner/OWNER-MNT"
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
            },
            "tags": {
                "tag": []
            }
        },
        "object": {
            "type": "person",
            "link": {
                "xlink:type": "locator",
                "xlink:href": "http://rest.db.ripe.net/lookup/test/person/TP1-TEST"
            },
            "source": {
                "id": "test"
            },
            "primary-key": {
                "attribute": [
                    {
                        "name": "nic-hdl",
                        "value": "TP1-TEST"
                    }
                ]
            },
            "attributes": {
                "attribute": [
                    {
                        "name": "person",
                        "value": "Test Person"
                    },
                    {
                        "name": "address",
                        "value": "Singel 258"
                    },
                    {
                        "name": "phone",
                        "value": "+31 6 12345678"
                    },
                    {
                        "name": "nic-hdl",
                        "value": "TP1-TEST"
                    },
                    {
                        "link": {
                            "xlink:type": "locator",
                            "xlink:href": "http://rest.db.ripe.net/lookup/test/mntner/OWNER-MNT"
                        },
                        "name": "mnt-by",
                        "value": "OWNER-MNT",
                        "referenced-type": "mntner"
                    },
                    {
                        "name": "changed",
                        "value": "dbtest@ripe.net 20120101"
                    },
                    {
                        "name": "source",
                        "value": "TEST"
                    }
                ]
            },
            "tags": {
                "tag": []
            }
        }
    }
}}
```