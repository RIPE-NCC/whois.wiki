Create an object in the RIPE database.

#### Resources

* `http://rest.db.ripe.net/create`
* `https://rest.db.ripe.net/create`
* `http://rest-test.db.ripe.net/create`
* `https://rest-test.db.ripe.net/create`

#### Method: POST

#### URI Format: /{source}/{objecttype}?password={password}...

#### URI Parameters
|name|description|
|----|-----------|
|source|RIPE or TEST|
|objecttype|RPSL object type|


#### Query Parameters
|name|description|
|----|-----------|
|password|Password for maintainer authentication (one or more values).|
	
#### Request Body
See below examples


#### Response Body

The response body will contain the newly created object.

#### Status Codes
|code|description|
|----|-----------|
|200|Success (object created).|
|400|Bad request.|

## Examples

* Example XML Request:

```
curl -X POST -H "Content-Type: application/xml" --data @form.txt https://rest.db.ripe.net/create?password=...
```

* Example XML request body:

```xml
<?xml version="1.0" encoding="UTF-8" standalone="no"?>
<whois-resources>
    <objects>
        <object type="person">
            <source id="RIPE"/>
            <attributes>
                <attribute name="person" value="Pauleth Palthen"/>
                <attribute name="address" value="Singel 258"/>
                <attribute name="phone" value="+31-1234567890"/>
                <attribute name="e-mail" value="ppalse@ripe.net"/>
                <attribute name="mnt-by" value="OWNER-MNT"/>
                <attribute name="nic-hdl" value="AUTO-1"/>
                <attribute name="changed" value="ppalse@ripe.net 20101228"/>
                <attribute name="source" value="RIPE"/>
            </attributes>
        </object>
    </objects>
</whois-resources>
```

* XML response body:

```xml
<?xml version="1.0" encoding="UTF-8" standalone="no"?>
<whois-resources xmlns:xlink="http://www.w3.org/1999/xlink">
    <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/whois/create?password=test"/>
    <objects>
        <object type="person">
            <source id="RIPE"/>
            <attributes>
                <attribute name="person" value="Pauleth Palthen"/>
                <attribute name="address" value="Singel 258"/>
                <attribute name="phone" value="+31-1234567890"/>
                <attribute name="e-mail" value="ppalse@ripe.net"/>
                <attribute name="mnt-by" value="OWNER-MNT" referenced-type="mntner">
                    <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/test/mntner/OWNER-MNT"/>
                </attribute>
                <attribute name="nic-hdl" value="PP1-RIPE"/>
                <attribute name="changed" value="ppalse@ripe.net 20101228"/>
                <attribute name="source" value="RIPE"/>
            </attributes>
        </object>
    </objects>
</whois-resources>
```

* Example JSON Request:

```
curl -X POST -H "Content-Type: application/json" -H "Accept: application/json" --data @form.txt https://rest.db.ripe.net/create?password=...
```

* JSON request body:

```json
{
  "objects": {
    "object": [
      {
        "source": {
          "id": "RIPE"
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
              "name": "mnt-by",
              "value": "OWNER-MNT"
            },
            {
              "name": "nic-hdl",
              "value": "AUTO-1"
            },
            {
              "name": "remarks",
              "value": "remark"
            },
            {
              "name": "changed",
              "value": "noreply@test.net 20130101"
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

* JSON Response Body:

```json
{
  "link" : {
    "xlink:type" : "locator",
    "xlink:href" : "http://rest.db.ripe.net/whois/create?password=test"
  },
  "objects" : {
    "object" : [ {
      "type" : "person",
      "link" : {
        "xlink:type" : "locator",
        "xlink:href" : "http://rest.db.ripe.net/test/person/PP1-TEST"
      },
      "source" : {
        "id" : "RIPE"
      },
      "primary-key" : {
        "attribute" : [ {
          "name" : "nic-hdl",
          "value" : "PP1-TEST"
        } ]
      },
      "attributes" : {
        "attribute" : [ {
          "name" : "person",
          "value" : "Pauleth Palthen"
        }, {
          "name" : "address",
          "value" : "Singel 258"
        }, {
          "name" : "phone",
          "value" : "+31-1234567890"
        }, {
          "name" : "e-mail",
          "value" : "noreply@ripe.net"
        }, {
          "link" : {
            "xlink:type" : "locator",
            "xlink:href" : "http://rest.db.ripe.net/test/mntner/OWNER-MNT"
          },
          "name" : "mnt-by",
          "value" : "OWNER-MNT",
          "referenced-type" : "mntner"
        }, {
          "name" : "nic-hdl",
          "value" : "PP1-TEST"
        }, {
          "name" : "changed",
          "value" : "noreply@test.net 20130101"
        }, {
          "name" : "remarks",
          "value" : "remark"
        }, {
          "name" : "source",
          "value" : "RIPE"
        } ]
      }
    } ]
  }
}
```