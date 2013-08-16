### /metadata/sources

***
Mount Point: /metadata/sources
***

### GET
***

List available sources.

Example:
```
http://rest.db.ripe.net/metadata/sources.json
```

Example XML response:
```xml
<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<whois-resources xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xmlns:xlink="http://www.w3.org/1999/xlink"
service="getSupportedDataSources"
xsi:noNamespaceSchemaLocation="http://rest.db.ripe.net/api-doc/whois-resources.xsd">
<link xlink:type="locator" xlink:href="http://rest.db.ripe.net/metadata/sources"/>
<sources>
<source name="RIPE" id="ripe"/>
<source name="TEST" id="test"/>
</sources>
<grs-sources>
<source name="TEST-GRS" id="test-grs" grs-id="test-grs"/>
</grs-sources>
</whois-resources>
```

Example JSON response:
```json
{
"whois-resources" : {
"service" : "getSupportedDataSources",
"link" : {
"xlink:type" : "locator",
"xlink:href" : "http://rest.db.ripe.net/metadata/sources"
},
"sources" : {
"source" : [ {
"name" : "RIPE",
"id" : "ripe"
}, {
"name" : "TEST",
"id" : "test"
} ]
},
"grs-sources" : {
"source" : [ {
"name" : "TEST-GRS",
"id" : "test-grs",
"grs-id" : "test-grs"
} ]
}
}
}
```

### Parameters
|name|description|type|default|
|----|-----------|----|-------|
|source|Source name (RIPE or TEST).|path|
|objectType|Object type of given object.|path|	
|key|Primary key of the given object.|path|	

### Response Body

|element:|(custom)|
|--------|---------------|
|media types:|application/xml, application/json|

Returns all available sources.

### Status Codes
|code|description|
|----|-----------|
|200|Request successful
|
