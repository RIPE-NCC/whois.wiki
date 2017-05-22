Lookup abuse contact email for an internet resource (IPv4 address, range or prefix, IPv6 address or prefix, AS number).

#### Locations

* `http://rest.db.ripe.net/abuse-contact`
* `https://rest.db.ripe.net/abuse-contact`
* `http://rest-test.db.ripe.net/abuse-contact`
* `https://rest-test.db.ripe.net/abuse-contact`

#### HTTP Method: GET

#### URI Format: /abuse-contact/{resource}

#### URI Path Parameters

|name|description|
|----|-----------|
|resource|IPv4 address, range or prefix, IPv6 address or prefix, AS number|

#### URI Query Parameters

None.
	
#### HTTP Response Body

An [AbuseResources](WHOIS-REST-API-AbuseResources) containing locator URIs to matching objects.

#### HTTP Status Codes
|code|description|
|----|-----------|
|200|Matching resource found and abuse contact returned correctly|
|404|Resource specified was not found|


### Examples

```
curl http://rest-test.db.ripe.net/abuse-contact/AS3333
```

Example XML response:
```xml
<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<abuse-resources xmlns:xlink="http://www.w3.org/1999/xlink" service="abuse-contact">
    <link xlink:type="locator" xlink:href="http://rest.db.ripe.net/abuse-contact/AS3333"/>
    <parameters>
        <primary-key value="AS3333"/>
    </parameters>
    <abuse-contacts key="AA1-RIPE" email="abuse@ripe.net"/>
    <terms-and-conditions xlink:type="locator" xlink:href="http://www.ripe.net/db/support/db-terms-conditions.pdf"/>
</abuse-resources>
```

Example JSON response:
```json
{
  "service" : "abuse-contact",
  "link" : {
    "type" : "locator",
    "href" : "http://rest.db.ripe.net/abuse-contact/AS3333"
  },
  "parameters" : {
    "primary-key" : {
      "value" : "AS3333"
    }
  },
  "abuse-contacts" : {
    "key": "AS1-RIPE",
    "email" : "abuse@ripe.net"
  },
  "terms-and-conditions" : {
    "type" : "locator",
    "href" : "http://www.ripe.net/db/support/db-terms-conditions.pdf"
  }
}
```