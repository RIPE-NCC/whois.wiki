The modify service supports adding, removing or replacing individual attributes on an RPSL object:

* add new attributes
* add new attributes starting at index N (index starts at zero)
* replace all attributes of a certain type
* remove all attributes of a certain type
* remove the Nth attribute

### Resources

* `http://rest.db.ripe.net/modify`
* `https://rest.db.ripe.net/modify`
* `http://rest-test.db.ripe.net/modify`
* `https://rest-test.db.ripe.net/modify`

### URI Format: /modify/{objectType}/{key}?password={password}...

### URI Parameters

|name|description|
|----|-----------|
|objectType|Object type of given object.|
|key|Primary key of given object.|

### Query Parameters
|name|description|
|----|-----------|
|password|Password for maintainer authentication (one or more values).|

### Response Body

* element: `whois-resources`
* media types: `application/xml`, `text/json`, `text/xml`, `application/json`

### Status Codes
|code|description|
|----|-----------|
|204|Successful modification.|
|400|Incorrect value objectType or key (or when applicable, index).|
|401|Incorrect password.|
|404|Object not found.|

### Examples

#### Add new attributes

```
curl -X POST -H "Content-Type: application/xml" --data @form.txt https://rest.db.ripe.net/modify/person/PP1-RIPE?password=...
```

Example XML request:
```xml
<?xml version="1.0" encoding="UTF-8" standalone="no"?>
<whois-modify>
    <add>
        <attributes>
            <attribute name="phone" value="+31 20 535 4444"/>
            <attribute name="fax-no" value="+31 20 535 4445"/>
        </attributes>
    </add>
</whois-modify>
```

Example XML response:
```xml
<?xml version="1.0" encoding="UTF-8" standalone="no" ?>
<whois-resources service="lookup" xmlns:xlink="http://www.w3.org/1999/xlink">
    <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/lookup/ripe/person/PP1-RIPE"/>
    <objects>
        <object type="person">
            <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/lookup/test/person/PP1-RIPE"/>
            <source id="test"/>
            <primary-key>
                <attribute name="nic-hdl" value="PP1-RIPE"/>
            </primary-key>
            <attributes>
                <attribute name="person" value="Pauleth Palthen"/>
                <attribute name="address" value="RIPE Network Coordination Centre (NCC)"/>
                <attribute name="address" value="P.O. Box 10096"/>
                <attribute name="address" value="1001 EB Amsterdam"/>
                <attribute name="address" value="The Netherlands"/>
                <attribute name="remarks" value="This is our new address!"/>
                <attribute name="phone" value="+31 20 535 4444"/>
                <attribute name="fax-no" value="+31 20 535 4445"/>
                <attribute name="e-mail" value="ppalse@ripe.net"/>
                <attribute name="changed" value="ppalse@ripe.net 20101228"/>
                <attribute name="mnt-by" value="OWNER-MNT" referenced-type="mntner">
                    <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/lookup/ripe/mntner/OWNER-MNT"/>
                </attribute>
                <attribute name="nic-hdl" value="PP1-RIPE"/>
                <attribute name="source" value="RIPE"/>
            </attributes>
        </object>
    </objects>
</whois-resources>
```

Example JSON request:
```json
{
    "add": {
        "attributes": {
            "attribute": [
                {
                    "name": "phone",
                    "value": "+31 20 535 4444"
                },
                {
                    "name": "fax-no",
                    "value": "+31 20 535 4445"
                }
            ]
        }
    }
}
```

Example JSON response:
```json
{
    "whois-resources": {
        "service": "lookup",
        "link": {
            "xlink:type": "locator",
            "xlink:href": "http://apps.db.ripe.net:64499/whois/modify/ripe/person/PP1-RIPE?password=test"
        },
        "objects": {
            "object": [
                {
                    "type": "person",
                    "link": {
                        "xlink:type": "locator",
                        "xlink:href": "http://rest.db.ripe.net/lookup/ripe/person/PP1-RIPE"
                    },
                    "source": {
                        "id": "ripe"
                    },
                    "primary-key": {
                        "attribute": [
                            {
                                "name": "nic-hdl",
                                "value": "PP1-RIPE"
                            }
                        ]
                    },
                    "attributes": {
                        "attribute": [
                            {
                                "name": "person",
                                "value": "Pauleth Palthen"
                            },
                            {
                                "name": "address",
                                "value": "Singel 258"
                            },
                            {
                                "name": "phone",
                                "value": "+31-1234567890"
                            },
                            {
                                "name": "phone",
                                "value": "+31 20 535 4444"
                            },
                            {
                                "name": "fax-no",
                                "value": "+31 20 535 4445"
                            },
                            {
                                "name": "e-mail",
                                "value": "noreply@ripe.net"
                            },
                            {
                                "name": "nic-hdl",
                                "value": "PP1-RIPE"
                            },
                            {
                                "name": "remarks",
                                "value": "remark"
                            },
                            {
                                "link": {
                                    "xlink:type": "locator",
                                    "xlink:href": "http://rest.db.ripe.net/lookup/ripe/mntner/OWNER-MNT"
                                },
                                "name": "mnt-by",
                                "value": "OWNER-MNT",
                                "referenced-type": "mntner"
                            },
                            {
                                "name": "changed",
                                "value": "noreply@ripe.net 20120101"
                            },
                            {
                                "name": "source",
                                "value": "RIPE"
                            }
                        ]
                    }
                }
            ]
        }
    }
}
```

#### Add new attributes starting at index N

Example XML request:
```xml
<whois-modify>
    <add index="6">
        <attributes>
            <attribute name="remarks" value="These remark lines will be added"/>
            <attribute name="remarks" value="starting from index 6 (line 7) !"/>
        </attributes>
    </add>
</whois-modify>
```

#### Replace all attributes of a certain type

Example XML request:
```xml
<whois-modify>
    <replace attribute-type="address">
        <attributes>
            <attribute name="address" value="RIPE Network Coordination Centre (NCC)"/>
            <attribute name="address" value="P.O. Box 10096"/>
            <attribute name="address" value="1001 EB Amsterdam"/>
            <attribute name="address" value="The Netherlands"/>
            <attribute name="remarks" value="This is our new address!"/>
        </attributes>
    </replace>
</whois-modify>
```

#### Remove all attributes of a certain type

Example XML request:
```xml
<whois-modify>
    <remove attribute-type="remarks"/>
</whois-modify>
```

#### Remove the Nth attribute

Example XML request:
```xml
<whois-modify>
    <remove index="6"/>
</whois-modify>
```
