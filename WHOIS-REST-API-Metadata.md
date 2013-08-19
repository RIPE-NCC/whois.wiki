* [Metadata (list sources)](#listsources)
* [Metadata (object template)](#objecttemplate)

***
### <a id="listsources">Metadata (list sources)</a>
***

List available sources.

### Resources

* `http://rest.db.ripe.net/metadata/sources`
* `https://rest.db.ripe.net/metadata/sources`
* `http://rest-test.db.ripe.net/metadata/sources`
* `https://rest-test.db.ripe.net/metadata/sources`

### URI Format: /metadata/sources

### URI Parameters

None.

### Response Body

* element: `(custom)`
* media types: `application/xml`, `application/json`

Returns all available sources.

### Status Codes
|code|description|
|----|-----------|
|200|Request successful|

Example:
```
http://rest.db.ripe.net/metadata/sources.json
```

Example XML response:
```xml
<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<whois-resources xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xmlns:xlink="http://www.w3.org/1999/xlink" service="getSupportedDataSources" xsi:noNamespaceSchemaLocation="http://rest.db.ripe.net/api-doc/whois-resources.xsd">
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
  "whois-resources": {
    "service": "getSupportedDataSources",
    "link": {
      "xlink:type": "locator",
      "xlink:href": "http:\/\/rest.db.ripe.net\/metadata\/sources"
    },
    "sources": {
      "source": [
        {
          "name": "RIPE",
          "id": "ripe"
        },
        {
          "name": "TEST",
          "id": "test"
        }
      ]
    },
    "grs-sources": {
      "source": [
        {
          "name": "TEST-GRS",
          "id": "test-grs",
          "grs-id": "test-grs"
        }
      ]
    }
  }
}
```


***
### <a id="objecttemplate">Metadata (Object Template)</a>
***
Returns the RPSL template for given object type.

### Resources

* `http://rest.db.ripe.net/metadata/template`
* `https://rest.db.ripe.net/metadata/template`
* `http://rest-test.db.ripe.net/metadata/template`
* `https://rest-test.db.ripe.net/metadata/template`

### URI Format: /metadata/templates/{objectType}

### URI Parameters

|name|description|type|default|
|----|-----------|----|-------|
|objectType|The object type for which the template is requested|

### Response Body

* element: `(custom)`
* media types: `application/xml`, `application/json`

Returns the object template for requested type

### Status Codes
|code|description|
|----|-----------|
|200|Request successful|
|400|Illegal input - incorrect objectType|

## Examples

Example querying for the template of PERSON:
```
curl http://rest.db.ripe.net/metadata/templates/person.xml
```

Example XML response:
```xml
<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<template-resources xmlns:xlink="http://www.w3.org/1999/xlink" service="getObjectTemplate">
<link xlink:type="locator" xlink:href="http://rest.db.ripe.net/metadata/templates/person"/>
<templates>
    <template type="person">
        <source id="ripe"/>
        <attributes>
            <attribute name="person" requirement="MANDATORY" cardinality="SINGLE" keys="LOOKUP_KEY"/>
            <attribute name="address" requirement="MANDATORY" cardinality="MULTIPLE" keys=""/>
            <attribute name="phone" requirement="MANDATORY" cardinality="MULTIPLE" keys=""/>
            <attribute name="fax-no" requirement="OPTIONAL" cardinality="MULTIPLE" keys=""/>
            <attribute name="e-mail" requirement="OPTIONAL" cardinality="MULTIPLE" keys="LOOKUP_KEY"/>
            <attribute name="org" requirement="OPTIONAL" cardinality="MULTIPLE" keys="INVERSE_KEY"/>
            <attribute name="nic-hdl" requirement="MANDATORY" cardinality="SINGLE" keys="PRIMARY_KEY LOOKUP_KEY"/>
            <attribute name="remarks" requirement="OPTIONAL" cardinality="MULTIPLE" keys=""/>
            <attribute name="notify" requirement="OPTIONAL" cardinality="MULTIPLE" keys="INVERSE_KEY"/>
            <attribute name="abuse-mailbox" requirement="OPTIONAL" cardinality="MULTIPLE" keys="INVERSE_KEY"/>
            <attribute name="mnt-by" requirement="MANDATORY" cardinality="MULTIPLE" keys="INVERSE_KEY"/>
            <attribute name="changed" requirement="MANDATORY" cardinality="MULTIPLE" keys=""/>
            <attribute name="source" requirement="MANDATORY" cardinality="SINGLE" keys=""/>
        </attributes>
    </template>
</templates>
</template-resources>
```

Example JSON response:
```json
{
  "template-resources": {
    "service": "getObjectTemplate",
    "link": {
      "xlink:type": "locator",
      "xlink:href": "http:\/\/rest.db.ripe.net\/metadata\/templates\/person"
    },
    "templates": {
      "template": [
        {
          "type": "person",
          "source": {
            "id": "ripe"
          },
          "attributes": {
            "attribute": [
              {
                "name": "person",
                "requirement": "MANDATORY",
                "cardinality": "SINGLE",
                "keys": [
                  "LOOKUP_KEY"
                ]
              },
              {
                "name": "address",
                "requirement": "MANDATORY",
                "cardinality": "MULTIPLE",
                "keys": [
                ]
              },
              {
                "name": "phone",
                "requirement": "MANDATORY",
                "cardinality": "MULTIPLE",
                "keys": [
                ]
              },
              {
                "name": "fax-no",
                "requirement": "OPTIONAL",
                "cardinality": "MULTIPLE",
                "keys": [
                ]
              },
              {
                "name": "e-mail",
                "requirement": "OPTIONAL",
                "cardinality": "MULTIPLE",
                "keys": [
                  "LOOKUP_KEY"
                ]
              },
              {
                "name": "org",
                "requirement": "OPTIONAL",
                "cardinality": "MULTIPLE",
                "keys": [
                  "INVERSE_KEY"
                ]
              },
              {
                "name": "nic-hdl",
                "requirement": "MANDATORY",
                "cardinality": "SINGLE",
                "keys": [
                  "PRIMARY_KEY",
                  "LOOKUP_KEY"
                ]
              },
              {
                "name": "remarks",
                "requirement": "OPTIONAL",
                "cardinality": "MULTIPLE",
                "keys": [
                ]
              },
              {
                "name": "notify",
                "requirement": "OPTIONAL",
                "cardinality": "MULTIPLE",
                "keys": [
                  "INVERSE_KEY"
                ]
              },
              {
                "name": "abuse-mailbox",
                "requirement": "OPTIONAL",
                "cardinality": "MULTIPLE",
                "keys": [
                  "INVERSE_KEY"
                ]
              },
              {
                "name": "mnt-by",
                "requirement": "MANDATORY",
                "cardinality": "MULTIPLE",
                "keys": [
                  "INVERSE_KEY"
                ]
              },
              {
                "name": "changed",
                "requirement": "MANDATORY",
                "cardinality": "MULTIPLE",
                "keys": [
                ]
              },
              {
                "name": "source",
                "requirement": "MANDATORY",
                "cardinality": "SINGLE",
                "keys": [
                ]
              }
            ]
          }
        }
      ]
    }
  }
}
```