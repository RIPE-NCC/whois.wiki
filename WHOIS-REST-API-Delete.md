Deletes an object from the Database.

#### Locations

* `https://rest.db.ripe.net`
* `https://rest-test.db.ripe.net`

HTTPS is mandatory.

#### Method: DELETE

#### URI Format: /{source}/{objectType}/{key}?password={password}...&reason={reason}

#### URI Parameters

|name|description|
|----|-----------|
|source|RIPE or TEST (depending on location)|
|objectType|object type.|
|key|Requested RPSL Object primary key.|

### Query Parameters

|name|description|
|----|-----------|
|password|Password for maintainer authentication (one or more values). Mandatory.|
|reason|Reason for deleting given object. Optional.|

#### Request Body

Must be empty.

#### Response Body

A [WhoisResource](WHOIS REST API WhoisResources) containing the (filtered) deleted object.

#### Status Codes
|code|description|
|----|-----------|
|200|Successful delete.|
|400|Bad request - invalid syntax for object type or key.|
|401|Incorrect password.|
|404|Object not found.|

### Examples

Example Request:
```
curl -X DELETE https://rest.db.ripe.net/ripe/person/TP1-TEST?password=123
```

Example XML Response:
```xml
<?xml version="1.0"?>
<whois-resources xmlns:xlink="http://www.w3.org/1999/xlink">
<objects>
    <object xmlns="" type="person">
        <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/test/person/TP1-TEST"/>
        <source id="test"/>
        <primary-key>
            <attribute name="nic-hdl" value="TP1-TEST"/>
        </primary-key>
        <attributes>
            <attribute name="person" value="Test Person"/>
            <attribute name="address" value="test"/>
            <attribute name="phone" value="+31 123 4567"/>
            <attribute name="nic-hdl" value="TP1-TEST"/>
            <attribute name="mnt-by" value="TEST-DBM-MNT" referenced-type="mntner">
                <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/ripe/mntner/TEST-DBM-MNT"/>
            </attribute>
            <attribute name="source" value="RIPE" comment="Filtered"/>
        </attributes>
        <tags/>
    </object>
</objects>
<terms-and-conditions xmlns="" xlink:type="locator" xlink:href="http://www.ripe.net/db/support/db-terms-conditions.pdf"/>
</whois-resources>
```
