
Lookup geolocation and language attributes for a particular IPv4 or IPv6 address.

The response format is specified using a HTTP Accept header. If not specified, the default response format is XML.

### Resources

* `http://rest.db.ripe.net/geolocation`
* `https://rest.db.ripe.net/geolocation`
* `http://rest-test.db.ripe.net/geolocation`
* `https://rest-test.db.ripe.net/geolocation`

### Parameters
|name|description|type|default|
|----|-----------|----|-------|
|source|Source name (TEST or RIPE)|query|	
|ipkey|IPv4 or IPv6 address|query|
	
### Response Body

|element|whois-resources|
|--------|---------------|
|media types|application/xml, text/json, text/xml, application/json|

Returns geolocation information for the specified address.

### Status Codes
|code|description|
|----|-----------|
|200|Geolocation and/or language data was found for the specified address|
|404|No geolocation data found, or the address does not exist|


## Examples

```
curl https://rest.db.ripe.net/geolocation?source=test&ipkey=10.0.0.0
```

Example XML response:
```xml
<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<whois-resources xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
                 xmlns:xlink="http://www.w3.org/1999/xlink" service="geolocation-finder"
                 xsi:noNamespaceSchemaLocation="http://rest.db.ripe.net/api-doc/whois-resources.xsd">
    <link xlink:type="locator" xlink:href="https://rest.db.ripe.net/geolocation?source=test&ipkey=10.0.0.0"/>
    <geolocation-attributes>
        <location value="52.375599 4.899902">
            <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/lookup/test/inetnum/10.0.0.0 - 10.255.255.255"/>
        </location>
        <language value="EN">
            <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/lookup/test/inetnum/10.0.0.0 - 10.255.255.255"/>
        </language>
    </geolocation-attributes>
</whois-resources>
```

Example JSON response:
```json
{
    "whois-resources": {
        "service": "geolocation-finder",
        "link": {
            "xlink:type": "locator",
            "xlink:href": "https://rest.db.ripe.net/geolocation?source=test&ipkey=10.0.0.0"
        },
        "geolocation-attributes": {
            "location": [
                {
                    "value": "52.375599 4.899902",
                    "link": {
                        "xlink:type": "locator",
                        "xlink:href": "https://rest.db.ripe.net/lookup/test/inetnum/10.0.0.0 - 10.255.255.255"
                    }
                }
            ],
            "language": [
                {
                    "value": "EN",
                    "link": {
                        "xlink:type": "locator",
                        "xlink:href": "https://rest.db.ripe.net/lookup/test/inetnum/10.0.0.0 - 10.255.255.255"
                    }
                }
            ]
        }
    }
}
```

For further background information on the Geolocation feature, refer to the RIPE Labs article here: https://labs.ripe.net/Members/denis/geolocation-prototype-for-ripe-database
