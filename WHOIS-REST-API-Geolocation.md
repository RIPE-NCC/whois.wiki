Lookup geolocation and language attributes for a particular IPv4 or IPv6 address.

Returns geolocation information for the specified address.

For further background information on the Geolocation feature, refer to the RIPE Labs article here: https://labs.ripe.net/Members/denis/geolocation-prototype-for-ripe-database

#### Locations

* `http://rest.db.ripe.net/geolocation`
* `https://rest.db.ripe.net/geolocation`
* `http://rest-test.db.ripe.net/geolocation`
* `https://rest-test.db.ripe.net/geolocation`

#### HTTP Method: GET

#### URI Format: /geolocation?ipkey={key}

#### URI Path Parameters

None.

#### URI Query Parameters
|name|description|
|----|-----------|
|key|IPv4 or IPv6 address|
	
#### HTTP Response Body

A [WhoisResource](WHOIS REST API WhoisResources) containing locator URIs to matching objects.

If an error occurs while handling the request, the response error will be in plaintext.

#### HTTP Status Codes
|code|description|
|----|-----------|
|200|Geolocation and/or language data was found for the specified address|
|404|No geolocation data found, or the address does not exist|


### Examples

```
curl https://rest.db.ripe.net/geolocation?ipkey=10.0.0.0
```

Example XML response:
```xml
<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<whois-resources xmlns:xlink="http://www.w3.org/1999/xlink">
    <link xlink:type="locator" xlink:href="https://rest.db.ripe.net/geolocation?source=test&ipkey=10.0.0.0"/>
    <service name="geolocation-finder"/>
    <geolocation-attributes>
        <location value="52.375599 4.899902">
            <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/lookup/test/inetnum/10.0.0.0 - 10.255.255.255"/>
        </location>
        <language value="EN">
            <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/lookup/test/inetnum/10.0.0.0 - 10.255.255.255"/>
        </language>
    </geolocation-attributes>
    <terms-and-conditions xlink:type="locator" xlink:href="http://www.ripe.net/db/support/db-terms-conditions.pdf"/>
</whois-resources>
```

Example JSON response:
```json
{
  "link": {
    "xlink:type": "locator",
    "xlink:href": "https://rest.db.ripe.net/geolocation?source=test&ipkey=10.0.0.0"
  },
  "service" : {
    "name" : "geolocation-finder"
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
  },
  "terms-and-conditions" : {
      "xlink:type" : "locator",
      "xlink:href" : "http://www.ripe.net/db/support/db-terms-conditions.pdf"
  }
}
```