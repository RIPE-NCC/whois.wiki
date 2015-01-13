Create an object in the RIPE database.

#### Locations

* `https://rest.db.ripe.net`
* `https://rest-test.db.ripe.net`

HTTPS is mandatory.

#### Method: POST

#### URI Format: /{source}/{objectType}?password={password}...

#### URI Path Parameters
|name|description|
|----|-----------|
|source|RIPE or TEST (depending on location)|
|objectType|object type.|


#### URI Query Parameters
|name|description|
|----|-----------|
|password|Password for maintainer authentication (one or more values).|
|unformatted|Keep the formatting of the resource as provided in the request (spaces, end-of-lines) .|
|dryrun|Optional. Perform validation but don't save the update. |

#### HTTP Request Body
A [WhoisResource](WHOIS REST API WhoisResources) containing the object to be created.

For more details on how an object is composed, please refer to the RIPE Database Update Reference Manual in the Database document library: http://www.ripe.net/data-tools/support/documentation

#### HTTP Response Body
A [WhoisResource](WHOIS REST API WhoisResources) containing the newly created, unfiltered object.


#### HTTP Status Codes
|code|description|
|----|-----------|
|200|Success (object created).|
|400|Bad request.|
|401|Incorrect password.|
|409|Object already exists in the database.|

## Examples

* Example XML Request:

```
curl -X POST -H 'Content-Type: application/xml' --data @form.txt 'https://rest.db.ripe.net/ripe/person?password=...'
```

* Example XML request body (the content of the local file form.txt):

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
                <attribute name="e-mail" value="noreply@ripe.net"/>
                <attribute name="mnt-by" value="OWNER-MNT"/>
                <attribute name="nic-hdl" value="AUTO-1"/>
                <attribute name="changed" value="noreply@ripe.net 20120101"/>
                <attribute name="source" value="RIPE"/>
            </attributes>
        </object>
    </objects>
</whois-resources>
```

* XML response body:

```xml
<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<whois-resources xmlns:xlink="http://www.w3.org/1999/xlink">
    <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/ripe"/>
    <objects>
        <object type="person">
            <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/ripe/person/PP1-RIPE"/>
            <source id="ripe"/>
            <primary-key>
                <attribute name="nic-hdl" value="PP1-RIPE"/>
            </primary-key>
            <attributes>
                <attribute name="person" value="Pauleth Palthen"/>
                <attribute name="address" value="Singel 258"/>
                <attribute name="phone" value="+31-1234567890"/>
                <attribute name="e-mail" value="noreply@ripe.net"/>
                <attribute name="mnt-by" value="OWNER-MNT" referenced-type="mntner">
                    <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/ripe/mntner/OWNER-MNT"/>
                </attribute>
                <attribute name="nic-hdl" value="PP1-RIPE"/>
                <attribute name="changed" value="noreply@ripe.net 20120101"/>
                <attribute name="remarks" value="remark"/>
                <attribute name="source" value="RIPE"/>
            </attributes>
        </object>
    </objects>
    <terms-and-conditions xlink:type="locator" xlink:href="http://www.ripe.net/db/support/db-terms-conditions.pdf"/>
</whois-resources>
```

* Example JSON Request:

```
curl -X POST -H 'Content-Type: application/json' -H 'Accept: application/json' --data @form.txt 'https://rest.db.ripe.net/ripe/person?password=...'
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
```

* JSON Response Body:

```json
{
    "link": {
        "xlink:type": "locator",
        "xlink:href": "http://rest.db.ripe.net/ripe"
    },
    "objects": {
        "object": [
            {
                "type": "person",
                "link": {
                    "xlink:type": "locator",
                    "xlink:href": "http://rest.db.ripe.net/ripe/person/PP1-RIPE"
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
                            "name": "e-mail",
                            "value": "noreply@ripe.net"
                        },
                        {
                            "link": {
                                "xlink:type": "locator",
                                "xlink:href": "http://rest.db.ripe.net/ripe/mntner/OWNER-MNT"
                            },
                            "name": "mnt-by",
                            "value": "OWNER-MNT",
                            "referenced-type": "mntner"
                        },
                        {
                            "name": "nic-hdl",
                            "value": "PP1-RIPE"
                        },
                        {
                            "name": "changed",
                            "value": "noreply@ripe.net 20120101"
                        },
                        {
                            "name": "remarks",
                            "value": "remark"
                        },
                        {
                            "name": "source",
                            "value": "RIPE"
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

* Example request body with error in source and in admin-c attribute:

```xml
<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<whois-resources>
<objects>
    <object type="person">
        <source id="INVALID_SOURCE"/>
        <attributes>
            <attribute name="person" value="Pauleth Palthen"/>
            <attribute name="address" value="Singel 258"/>
            <attribute name="phone" value="+31-1234567890"/>
            <attribute name="e-mail" value="noreply@ripe.net"/>
            <attribute name="admin-c" value="INVALID"/>
            <attribute name="mnt-by" value="OWNER-MNT"/>
            <attribute name="nic-hdl" value="PP1-RIPE"/>
            <attribute name="changed" value="ppalse@ripe.net 20101228"/>
            <attribute name="source" value="INVALID_SOURCE"/>
        </attributes>
    </object>
</objects>
</whois-resources>
```

* Example XML response with error in source and in admin-c attribute:

```xml
<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<whois-resources xmlns:xlink="http://www.w3.org/1999/xlink">
<link xlink:type="locator" xlink:href="http://rest.db.ripe.net/ripe/person"/>
<objects>
    <object type="person">
        <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/invalid_source/person/PP1-RIPE"/>
        <source id="invalid_source"/>
        <primary-key>
            <attribute name="nic-hdl" value="PP1-RIPE"/>
        </primary-key>
        <attributes>
            <attribute name="person" value="Pauleth Palthen"/>
            <attribute name="address" value="Singel 258"/>
            <attribute name="phone" value="+31-1234567890"/>
            <attribute name="e-mail" value="noreply@ripe.net"/>
            <attribute name="admin-c" value="INVALID"/>
            <attribute name="mnt-by" value="OWNER-MNT" referenced-type="mntner">
                <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/invalid_source/mntner/OWNER-MNT"/>
            </attribute>
            <attribute name="nic-hdl" value="PP1-RIPE"/>
            <attribute name="changed" value="ppalse@ripe.net 20101228"/>
            <attribute name="source" value="INVALID_SOURCE"/>
        </attributes>
    </object>
</objects>
<errormessages>
    <errormessage severity="Error" text="Unrecognized source: %s">
        <args value="INVALID_SOURCE"/>
    </errormessage>
    <errormessage severity="Error" text="&quot;%s&quot; is not valid for this object type">
        <attribute name="admin-c" value="INVALID"/>
        <args value="admin-c"/>
    </errormessage>
</errormessages>
<terms-and-conditions xlink:type="locator" xlink:href="http://www.ripe.net/db/support/db-terms-conditions.pdf"/>
</whois-resources>
```

* Example JSON response with error in source and in admin-c attribute:

```json
{
  "link" : {
    "type" : "locator",
    "href" : "http://rest.db.ripe.net/ripe/person"
  },
  "objects" : {
    "object" : [ {
      "type" : "person",
      "link" : {
        "type" : "locator",
        "href" : "http://rest.db.ripe.net/invalid_source/person/PP1-RIPE"
      },
      "source" : {
        "id" : "invalid_source"
      },
      "primary-key" : {
        "attribute" : [ {
          "name" : "nic-hdl",
          "value" : "PP1-RIPE"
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
          "name" : "admin-c",
          "value" : "INVALID"
        }, {
          "link" : {
            "type" : "locator",
            "href" : "http://rest.db.ripe.net/invalid_source/mntner/OWNER-MNT"
          },
          "name" : "mnt-by",
          "value" : "OWNER-MNT",
          "referenced-type" : "mntner"
        }, {
          "name" : "nic-hdl",
          "value" : "PP1-RIPE"
        }, {
          "name" : "changed",
          "value" : "ppalse@ripe.net 20101228"
        }, {
          "name" : "source",
          "value" : "INVALID_SOURCE"
        } ]
      }
    } ]
  },
  "errormessages" : {
    "errormessage" : [ {
      "severity" : "Error",
      "text" : "Unrecognized source: %s",
      "args" : [ {
        "value" : "INVALID_SOURCE"
      } ]
    }, {
      "severity" : "Error",
      "attribute" : {
        "name" : "admin-c",
        "value" : "INVALID"
      },
      "text" : "\"%s\" is not valid for this object type",
      "args" : [ {
        "value" : "admin-c"
      } ]
    } ]
  },
  "terms-and-conditions" : {
    "type" : "locator",
    "href" : "http://www.ripe.net/db/support/db-terms-conditions.pdf"
  }
}
```
* Example dryrun requests:

```
curl -X POST --data @form.txt 'https://rest.db.ripe.net/ripe/person?dryrun=yes&password=...'

curl -X POST --data @form.txt 'https://rest.db.ripe.net/ripe/person?dryrun=true&password=...'
curl -X POST --data @form.txt 'https://rest.db.ripe.net/ripe/person?dryrun=&password=...'
```
