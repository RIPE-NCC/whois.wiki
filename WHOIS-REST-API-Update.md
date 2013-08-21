The update service replaces all of an objects attributes with a new set of attributes.

#### Resources

* `http://rest.db.ripe.net/update`
* `https://rest.db.ripe.net/update`
* `http://rest-test.db.ripe.net/update`
* `https://rest-test.db.ripe.net/update`

#### Method: PUT

#### URI Format: /update/{objectType}/{key}

#### URI Parameters
|name|description|
|----|-----------|
|objectType|The object type|
|key|Requested object key|

#### Query Parameters

|name|description|
|----|-----------|
|password|Password for maintainer authentication (one or more values).|

#### Response Body

* element: `whois-resources`
* media types: `application/xml`, `text/json`, `text/xml`, `application/json`

Returns all updates for the given RPSL object.

#### Status Codes
|code|description|
|----|-----------|
|200|Successful update|
|400|Bad request - incorrect value for object type or key|
|401|Incorrect password|
|404|Object not found|

### Examples

Example Request:
```
curl -X POST -H "Content-Type: application/xml" --data @form.txt https://rest.db.ripe.net/update/person/PP1-RIPE?password=...
```

Example XML request:
```xml
<?xml version="1.0" encoding="UTF-8" standalone="no" ?>
<whois-resources>
    <objects>
        <object type="person">
            <source id="ripe"/>
            <attributes>
                <attribute name="person" value="Pauleth Palthen"/>
                <attribute name="address" value="Singel 123"/>
                <attribute name="phone" value="+31-0987654321"/>
                <attribute name="e-mail" value="ppalse@ripe.net"/>
                <attribute name="mnt-by" value="OWNER-MNT" />
                <attribute name="nic-hdl" value="PP1-RIPE" />
                <attribute name="changed" value="ppalse@ripe.net 20101228"/>
                <attribute name="source" value="RIPE"/>
            </attributes>
        </object>
    </objects>
</whois-resources>
```

Example XML response:
```xml
<whois-resources service="lookup" xmlns:xlink="http://www.w3.org/1999/xlink">
    <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/lookup/ripe/person/PP1-RIPE"/>
    <objects>
        <object type="person">
            <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/lookup/ripe/person/PP1-RIPE"/>
            <source id="ripe"/>
            <primary-key>
                <attribute name="nic-hdl" value="PP1-RIPE"/>
            </primary-key>
            <attributes>
                <attribute name="person" value="Pauleth Palthen"/>
                <attribute name="address" value="Singel 123"/>
                <attribute name="phone" value="+31-0987654321"/>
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
```

Example of a JSON request body:

```json
{
  "objects": {
    "object": [
      {
        "source": {
          "id": "ripe"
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
              "value": "+31-0987654321"
            },
            {
              "name": "e-mail",
              "value": "ppalse@ripe.net"
            },
            {
              "name": "nic-hdl",
              "value": "PP1-RIPE"
            },
            {
              "name": "mnt-by",
              "value": "OWNER-MNT"
            },
            {
              "name": "changed",
              "value": "ppalse@ripe.net 20101228"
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
```

Example of a JSON success response:

```json
{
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
              "value": "+31-0987654321"
            },
            {
              "name": "e-mail",
              "value": "ppalse@ripe.net"
            },
            {
              "name": "nic-hdl",
              "value": "PP1-RIPE"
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
              "value": "ppalse@ripe.net 20101228"
            },
            {
              "name": "source",
              "value": "RIPE",
              "comment": "Filtered"
            }
          ]
        }
      }
    ]
  }
}
```