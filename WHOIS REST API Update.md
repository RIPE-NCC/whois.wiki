Updates an existing object in the RIPE Database.

#### Locations

* `https://rest.db.ripe.net`
* `https://rest-test.db.ripe.net`

HTTPS is mandatory.

#### Method: PUT

#### URI Format: /{source}/{objectType}/{key}

#### URI Path Parameters
|name|description|
|----|-----------|
|source|RIPE or TEST (depending on location)|
|objectType|The object type|
|key|Requested object key|

#### URI Query Parameters
|name|description|
|----|-----------|
|password|Password for maintainer authentication (one or more values).|
|unformatted|Keep the formatting of the resource as provided in the request (spaces, end-of-lines).|
|dryrun|Optional. Perform validation but don't save the update. |

#### HTTP Request Body
A [WhoisResource](WHOIS REST API WhoisResources) containing the new version of the specified objects.

For more details on how an object is composed, please refer to the RIPE Database Update Reference Manual in the Database document library: http://www.ripe.net/data-tools/support/documentation

#### HTTP Response Body
A [WhoisResource](WHOIS REST API WhoisResources) containing either the newly created, unfiltered object or the error message in case of a bad/unauthorized request.


#### HTTP Status Codes
|code|description|
|----|-----------|
|200|Successful update|
|400|Bad request - incorrect value for object type or key|
|401|Incorrect password|
|404|Object not found|

### Examples

Example XML Request:
```
curl -X PUT -H 'Content-Type: application/xml' --data @form.txt 'https://rest.db.ripe.net/ripe/person/PP1-RIPE?password=...'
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
                <attribute name="person" value="Pauleth Palthen"/>
                <attribute name="address" value="Singel 123"/>
                <attribute name="phone" value="+31-0987654321"/>
                <attribute name="e-mail" value="ppalse@ripe.net"/>
                <attribute name="changed" value="ppalse@ripe.net 20101228"/>
                <attribute name="mnt-by" value="OWNER-MNT" referenced-type="mntner">
                    <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/ripe/mntner/OWNER-MNT"/>
                </attribute>
                <attribute name="nic-hdl" value="PP1-RIPE"/>
                <attribute name="source" value="RIPE"/>
            </attributes>
        </object>
    </objects>
    <terms-and-conditions xlink:type="locator" xlink:href="http://www.ripe.net/db/support/db-terms-conditions.pdf"/>
</whois-resources>    
```

Example JSON Request:
```
curl -X PUT -H 'Content-Type: application/json' -H 'Accept:application/json' --data @form.txt 'https://rest.db.ripe.net/ripe/person/PP1-RIPE?password=...'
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
                "xlink:href": "http://rest.db.ripe.net/ripe/mntner/OWNER-MNT"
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
  },
    "terms-and-conditions" : {
        "xlink:type" : "locator",
        "xlink:href" : "http://www.ripe.net/db/support/db-terms-conditions.pdf"
    }
}
```

Example of a bad XML request when updating a mntner object using as request the person object from the first example:

```
curl -X PUT -H 'Content-Type: application/xml' --data @form.txt 'https://rest.db.ripe.net/ripe/mntner/PP1-RIPE?password=...'
```

Example XML error response:

```xml
<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<whois-resources xmlns:xlink="http://www.w3.org/1999/xlink">
    <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/ripe/mntner/PP1-RIPE"/>
    <errormessages>
        <errormessage severity="Error"
                      text="Object type and key specified in URI (%s: %s) do not match the WhoisResources contents">
            <args value="mntner"/>
            <args value="PP1-RIPE"/>
        </errormessage>
    </errormessages>
    <terms-and-conditions xlink:type="locator" xlink:href="http://www.ripe.net/db/support/db-terms-conditions.pdf"/>
</whois-resources>
```

Example of a bad JSON request when updating a mntner object using as request the person object from the first example:

```
curl -X PUT -H 'Content-Type: application/json'  -H 'Accept:application/json' --data @form.txt 'https://rest.db.ripe.net/ripe/person/PP1-RIPE?password=...'
```

Example JSON error response:

```json
{
  "link" : {
    "type" : "locator",
    "href" : "http://rest.db.ripe.net/ripe/mntner/PP1-RIPE"
  },
  "errormessages" : {
    "errormessage" : [ {
      "severity" : "Error",
      "text" : "Object type and key specified in URI (%s: %s) do not match the WhoisResources contents",
      "args" : [ {
        "value" : "mntner"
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
* Example dryrun requests:

```
curl -X PUT --data @form.txt 'https://rest.db.ripe.net/ripe/person/TP1-RIPE?dryrun=yes&password=...'

curl -X PUT --data @form.txt 'https://rest.db.ripe.net/ripe/person/TP1-RIPE?dryrun=true&password=...'
curl -X PUT --data @form.txt 'https://rest.db.ripe.net/ripe/person/TP1-RIPE?dryrun=&password=...'
```