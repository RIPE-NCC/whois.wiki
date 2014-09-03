There are two options available:

* [Metadata (list sources)](#listsources)
* [Metadata (object template)](#objecttemplate)

***

<a id="listsources"/>
## Metadata (list sources)

List available sources.

#### Locations

* `http://rest.db.ripe.net/metadata/sources`
* `https://rest.db.ripe.net/metadata/sources`
* `http://rest-test.db.ripe.net/metadata/sources`
* `https://rest-test.db.ripe.net/metadata/sources`

#### HTTP Method: GET

#### URI Format: /metadata/sources

#### URI Path Parameters

None.

#### HTTP Response Body

A [WhoisResource](WHOIS REST API WhoisResources) containing all available sources.

#### HTTP Status Codes

|code|description|
|----|-----------|
|200|Request successful|

#### Examples

```
http://rest.db.ripe.net/metadata/sources.json
```

Example XML response:
```xml
<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<whois-resources xmlns:xlink="http://www.w3.org/1999/xlink">
<link xlink:type="locator" xlink:href="http://rest.db.ripe.net/metadata/sources"/>
<service name="getSupportedDataSources"/>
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
  "link": {
    "xlink:type": "locator",
    "xlink:href": "http://rest.db.ripe.net/metadata/sources"
  }, 
  "service" : {
    "name" : "getSupportedDataSources"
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
```

***

<a id="objecttemplate">
## Metadata (Object Template)

Returns the RPSL template for given object type.

#### Resources

* `http://rest.db.ripe.net/metadata/templates`
* `https://rest.db.ripe.net/metadata/templates`
* `http://rest-test.db.ripe.net/metadata/templates`
* `https://rest-test.db.ripe.net/metadata/templates`

#### HTTP Method: GET

#### URI Format: /metadata/templates/{objectType}

#### URI Path Parameters

|name       |description                                         |type|default|
|-----------|----------------------------------------------------|----|-------|
|objectType |The object type for which the template is requested |

#### HTTP Response Body

A [WhoisResource](WHOIS REST API WhoisResources) containing the template of the specified type.

#### HTTP Status Codes
|code |description                             |
|-----|----------------------------------------|
| 200 | Request successful|
| 400 | Illegal input - incorrect objectType|

#### Examples

Example querying for the template of PERSON:
```
curl http://rest.db.ripe.net/metadata/templates/person.xml
```

Example XML response:
```xml
<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<template-resources xmlns:xlink="http://www.w3.org/1999/xlink">
<link xlink:type="locator" xlink:href="http://rest.db.ripe.net/metadata/templates/person"/>
<service name="getObjectTemplate"/>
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
  "service": "getObjectTemplate",
  "link": {
    "xlink:type": "locator",
    "xlink:href": "http://rest.db.ripe.net/metadata/templates/peering-set"
  },
  "service" : {
    "name" : "getObjectTemplate"
  },
  "templates": {
    "template": [
      {
        "type": "peering-set",
        "source": {
          "id": "ripe"
        },
        "attributes": {
          "attribute": [
            {
              "name": "peering-set",
              "requirement": "MANDATORY",
              "cardinality": "SINGLE",
              "keys": ["PRIMARY_KEY","LOOKUP_KEY"]
            },
            {
              "name": "descr",
              "requirement": "MANDATORY",
              "cardinality": "MULTIPLE",
              "keys": []
            },
            {
              "name": "peering",
              "requirement": "OPTIONAL",
              "cardinality": "MULTIPLE",
              "keys": []
            },
            {
              "name": "mp-peering",
              "requirement": "OPTIONAL",
              "cardinality": "MULTIPLE",
              "keys": []
            },
            {
              "name": "remarks",
              "requirement": "OPTIONAL",
              "cardinality": "MULTIPLE",
              "keys": []
            },
            {
              "name": "org",
              "requirement": "OPTIONAL",
              "cardinality": "MULTIPLE",
              "keys": ["INVERSE_KEY"]
            },
            {
              "name": "tech-c",
              "requirement": "MANDATORY",
              "cardinality": "MULTIPLE",
              "keys": ["INVERSE_KEY"]
            },
            {
              "name": "admin-c",
              "requirement": "MANDATORY",
              "cardinality": "MULTIPLE",
              "keys": ["INVERSE_KEY"]
            },
            {
              "name": "notify",
              "requirement": "OPTIONAL",
              "cardinality": "MULTIPLE",
              "keys": ["INVERSE_KEY"]
            },
            {
              "name": "mnt-by",
              "requirement": "MANDATORY",
              "cardinality": "MULTIPLE",
              "keys": ["INVERSE_KEY"]
            },
            {
              "name": "mnt-lower",
              "requirement": "OPTIONAL",
              "cardinality": "MULTIPLE",
              "keys": ["INVERSE_KEY"]
            },
            {
              "name": "changed",
              "requirement": "MANDATORY",
              "cardinality": "MULTIPLE",
              "keys": []
            },
            {
              "name": "source",
              "requirement": "MANDATORY",
              "cardinality": "SINGLE",
              "keys": []
            }
          ]
        }
      }
    ]
  }
}
```