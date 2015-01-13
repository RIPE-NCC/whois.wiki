Deletes an object from the Database.

#### Locations

* `https://rest.db.ripe.net`
* `https://rest-test.db.ripe.net`

HTTPS is mandatory.

#### Method: DELETE

#### URI Format: /{source}/{objectType}/{key}?password={password}...&reason={reason}

#### URI Path Parameters

|name|description|
|----|-----------|
|source|RIPE or TEST (depending on location)|
|objectType|object type.|
|key|Requested RPSL Object primary key.|

### URI Query Parameters

|name|description|
|----|-----------|
|password|Password for maintainer authentication (one or more values). Mandatory.|
|reason|Reason for deleting given object. Optional.|
|dryrun|Optional. Perform validation but don't delete the object. |

#### HTTP Request Body

Must be empty.

#### HTTP Response Body
A [WhoisResource](WHOIS REST API WhoisResources) containing the (filtered) deleted object.


#### HTTP Status Codes
|code|description|
|----|-----------|
|200|Successful delete.|
|400|Bad request - invalid syntax for object type or key.|
|401|Incorrect password.|
|404|Object not found.|

### Examples

* Example Request:
```
curl -X DELETE 'https://rest.db.ripe.net/ripe/person/pp1-ripe?password=123'
```

* Example XML Response for successful delete:

```xml
<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<whois-resources xmlns:xlink="http://www.w3.org/1999/xlink">
    <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/ripe/person/PP1-RIPE"/>
    <objects>
        <object type="person">
            <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/ripe/person/PP1-RIPE"/>
            <source id="test"/>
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
                <attribute name="source" value="TEST"/>
            </attributes>
        </object>
    </objects>
    <terms-and-conditions xlink:type="locator" xlink:href="http://www.ripe.net/db/support/db-terms-conditions.pdf"/>
</whois-resources>
```

* Example JSON Response for successful delete:

```json
{
  "link" : {
    "type" : "locator",
    "href" : "http://rest.db.ripe.net/ripe/person/PP1-RIPE"
  },
  "objects" : {
    "object" : [ {
      "type" : "person",
      "link" : {
        "type" : "locator",
        "href" : "http://rest.db.ripe.net/ripe/person/PP1-RIPE"
      },
      "source" : {
        "id" : "test"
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
          "link" : {
            "type" : "locator",
            "href" : "http://rest.db.ripe.net/ripe/mntner/OWNER-MNT"
          },
          "name" : "mnt-by",
          "value" : "OWNER-MNT",
          "referenced-type" : "mntner"
        }, {
          "name" : "nic-hdl",
          "value" : "PP1-RIPE"
        }, {
          "name" : "changed",
          "value" : "noreply@ripe.net 20120101"
        }, {
          "name" : "remarks",
          "value" : "remark"
        }, {
          "name" : "source",
          "value" : "TEST"
        } ]
      }
    } ]
  },
  "terms-and-conditions" : {
    "type" : "locator",
    "href" : "http://www.ripe.net/db/support/db-terms-conditions.pdf"
  }
}
```

* Example XML Response for bad request when trying to delete an object that is referenced by other objects:

```xml
<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<whois-resources xmlns:xlink="http://www.w3.org/1999/xlink">
    <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/ripe/person/PP1-RIPE"/>
    <objects>
        <object type="person">
            <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/ripe/person/PP1-RIPE"/>
            <source id="ripe"/>
            <primary-key>
                <attribute name="nic-hdl" value="PP1-RIPE"/>
            </primary-key>
            <attributes>
                <attribute name="person" value="Test Person"/>
                <attribute name="address" value="Singel 258"/>
                <attribute name="phone" value="+31 6 12345678"/>
                <attribute name="nic-hdl" value="PP1-RIPE"/>
                <attribute name="mnt-by" value="OWNER-MNT" referenced-type="mntner">
                    <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/ripe/mntner/OWNER-MNT"/>
                </attribute>
                <attribute name="changed" value="dbtest@ripe.net 20120101"/>
                <attribute name="source" value="RIPE"/>
            </attributes>
        </object>
    </objects>
    <errormessages>
        <errormessage severity="Error" text="Object [%s] %s is referenced from other objects">
            <args value="person"/>
            <args value="PP1-RIPE"/>
        </errormessage>
    </errormessages>
    <terms-and-conditions xlink:type="locator" xlink:href="http://www.ripe.net/db/support/db-terms-conditions.pdf"/>
</whois-resources>
```

* Example JSON Response for bad request when trying to delete an object that is referenced by other objects:

```json
{
  "link" : {
    "type" : "locator",
    "href" : "http://rest.db.ripe.net/ripe/person/PP1-RIPE"
  },
  "objects" : {
    "object" : [ {
      "type" : "person",
      "link" : {
        "type" : "locator",
        "href" : "http://rest.db.ripe.net/ripe/person/PP1-RIPE"
      },
      "source" : {
        "id" : "ripe"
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
          "value" : "Test Person"
        }, {
          "name" : "address",
          "value" : "Singel 258"
        }, {
          "name" : "phone",
          "value" : "+31 6 12345678"
        }, {
          "name" : "nic-hdl",
          "value" : "PP1-RIPE"
        }, {
          "link" : {
            "type" : "locator",
            "href" : "http://rest.db.ripe.net/ripe/mntner/OWNER-MNT"
          },
          "name" : "mnt-by",
          "value" : "OWNER-MNT",
          "referenced-type" : "mntner"
        }, {
          "name" : "changed",
          "value" : "dbtest@ripe.net 20120101"
        }, {
          "name" : "source",
          "value" : "RIPE"
        } ]
      }
    } ]
  },
  "errormessages" : {
    "errormessage" : [ {
      "severity" : "Error",
      "text" : "Object [%s] %s is referenced from other objects",
      "args" : [ {
        "value" : "person"
      }, {
        "value" : "PP1-RIPE"
      } ]
    } ]
  },
  "terms-and-conditions" : {
    "type" : "locator",
    "href" : "http://www.ripe.net/db/support/db-terms-conditions.pdf"
  }
}
```

* Example XML Response for incorrect password

```xml
<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<whois-resources xmlns:xlink="http://www.w3.org/1999/xlink">
    <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/ripe/person/PP1-RIPE"/>
    <objects>
        <object type="person">
            <link xlink:type="locator" xlink:href="rest.db.ripe.net/ripe/person/PP1-RIPE"/>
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
    <errormessages>
        <errormessage severity="Error"
                      text="Authorisation for [%s] %s failed&#xA;using &quot;%s:&quot;&#xA;not authenticated by: %s">
            <args value="person"/>
            <args value="PP1-RIPE"/>
            <args value="mnt-by"/>
            <args value="OWNER-MNT"/>
        </errormessage>
    </errormessages>
    <terms-and-conditions xlink:type="locator" xlink:href="http://www.ripe.net/db/support/db-terms-conditions.pdf"/>
</whois-resources>
```

* Example JSON Response for incorrect password

```json
{
  "link" : {
    "type" : "locator",
    "href" : "http://rest.db.ripe.net/ripe/person/PP1-RIPE"
  },
  "objects" : {
    "object" : [ {
      "type" : "person",
      "link" : {
        "type" : "locator",
        "href" : "http://rest.db.ripe.net/ripe/person/PP1-RIPE"
      },
      "source" : {
        "id" : "ripe"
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
          "link" : {
            "type" : "locator",
            "href" : "http://rest.db.ripe.net/ripe/mntner/OWNER-MNT"
          },
          "name" : "mnt-by",
          "value" : "OWNER-MNT",
          "referenced-type" : "mntner"
        }, {
          "name" : "nic-hdl",
          "value" : "PP1-RIPE"
        }, {
          "name" : "changed",
          "value" : "noreply@ripe.net 20120101"
        }, {
          "name" : "remarks",
          "value" : "remark"
        }, {
          "name" : "source",
          "value" : "RIPE"
        } ]
      }
    } ]
  },
  "errormessages" : {
    "errormessage" : [ {
      "severity" : "Error",
      "text" : "Authorisation for [%s] %s failed\nusing \"%s:\"\nnot authenticated by: %s",
      "args" : [ {
        "value" : "person"
      }, {
        "value" : "PP1-RIPE"
      }, {
        "value" : "mnt-by"
      }, {
        "value" : "OWNER-MNT"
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
curl -X DELETE 'https://rest.db.ripe.net/ripe/person/TP1-RIPE?dryrun=yes&password=...'

curl -X PUT --data @form.txt 'https://rest.db.ripe.net/ripe/person/TP1-RIPE?dryrun=true&password=...'
curl -X PUT --data @form.txt 'https://rest.db.ripe.net/ripe/person/TP1-RIPE?dryrun=&password=...'
```