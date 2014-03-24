## Description

The RIPE Database REST API uses a uniform format for transferring structured data.

#### XML structure
```xml
<?xml version="1.0" encoding="UTF-8"?>
<whois-resources>
    <link xlink:type="..." xlink:href="..."/>
    <parameters>...</parameters>
    <objects>
        <object>...</object>
        <object>...</object>
        <!--...more "object" elements...-->
    </objects>
    <sources>
        <source name="..." id="...">...</source>
        <source name="..." id="...">...</source>
        <!--...more "source" elements...-->
    </sources>
    <errormessages>
        <errormessage severity="..." text="…">...</errormessage>
        <!--...more "errormessage" elements...-->
    </errormessages>
    <grs-sources>
        <source name="..." id="..." grs-id="..."/>
        <source name="..." id="..." grs-id="..."> <!--...--> </source>
        <!--...more "source" elements...-->
    </grs-sources>
    <geolocation-attributes>...</geolocation-attributes>
    <versions>...</versions>
    <errormessages>...</errormessages>
    <terms-and-conditions xlink:type="locator" xlink:href="http://www.ripe.net/db/support/db-terms-conditions.pdf"/>
</whois-resources>
```

#### JSON structure
```json
{
    "link": {
        "type": "...",
        "href": "..."
    },
    "parameters": { },
    "objects": {
        "object": [
            { },
            { }
        ]
    },
    "sources": {
        "source": [
            { },
            { }
        ]
    },
    "errormessages" : {
        "errormessage" : [ 
            { },
            { } 
        ]
    },
    "grs-sources": {
        "source": [
            { },
            { }
        ]
    },
    "geolocation-attributes": { },
    "versions": { },
    "errormessages": {},
    "terms-and-conditions": {
         "xlink:type": "locator",
         "xlink:href": "http://www.ripe.net/db/support/db-terms-conditions.pdf"
    },
}
```

## Elements

* [link](#link)
* [parameters](#parameters)
* [objects](#objects) 
* [object](#object) 
* [tags](#tags)
* [geolocation-attributes](#geolocation)
* [sources](#sources) 
* [errorMessages](#errorMessages) 
* [versions](#versions) 
* [errormessages](#errormessages)

***

##

* <a id="link">**Link**</a>: pointer to the resource. 
 * The XLink format is used for the links (ref: http://en.wikipedia.org/wiki/XLink).
```xml
<link xlink:type="locator" xlink:href="http://rest-test.db.ripe.net/test/person/TP1-TEST"/>
```
```json
"link": {
    "xlink:type": "locator",
    "xlink:href": "http://rest-test.db.ripe.net/test/person/TP1-TEST"
}
```

***

* <a id="parameters">**Parameters**</a>: part of a search response, indicating which query flags were used.
 * Inverse-lookup: wraps a set of _inverse-attribute_
 * Inverse-attribute: _value_ of an inverse query flag
 * Type-filters: wraps a set of _type-filter_
 * Type-filter: _id_ = the RPSL object type to limit the search to
 * Flags: wraps a set of _flag_
 * Flag: the _value_ of a query flag
 * Query-strings: wraps a set of _query-string_
 * Query-string: the _value_ of the query string
 * Sources: wraps a set of _source_
 * Source: _id_ of RIPE database source
```xml
<parameters>
    <inverse-lookup/>
    <type-filters/>
    <flags>
        <flag value="r"/>
        ...
    </flags>
    <query-strings>
        <query-string value="LP1-TEST"/>
    </query-strings>
    <sources>
        <source id="TEST"/>
    </sources>
</parameters>
```
```json
"parameters": {
    "inverse-lookup": {"inverse-attribute": []},
    "type-filters": {"type-filter": []},
    "flags": {
        "flag": [{"value": "r"}, ...]
    },
    "query-strings": {
        "query-string": [{"value": "LP1-TEST"}]
    },
    "sources": {
        "source": [{"id": "TEST"}]
    }
}
```

***

* <a id="objects">**Objects**</a>: a set of (RPSL-) _object_ representations.
 * Type: the RPSL object type
 * Link: see above
 * Source: indication of which RIPE source object is registered in
 * Primary-key: searchable key in the RIPE database
 * Attributes: set of _attribute_ describing the RPSL object
 * Attribute: 
      * can be divided by mandatory:
          * name, value
      * and non-mandatory:
          * link (see Link), referenced-type: used to describe pointer to resource where _referenced-type_ is the RIPE object type.
  * comment
```xml
<objects>
    <object>...</object>
    ...
</objects>
```
```json
"objects": {
    "object": [ ... ]
}
```

***

* <a id="object">**Object**</a>: representation of a RPSL object. Contained within [Objects](#objects).
```xml
<object type="person">
    <link xlink:type="locator" xlink:href="http://rest-test.db.ripe.net/test/person/LP1-TEST"/>
    <source id="test"/>
    <primary-key>
        <attribute name="nic-hdl" value="LP1-TEST"/>
    </primary-key>
    <attributes>
        <attribute .../>
        ...
    </attributes>
    <tags/>
</object>
```
```json
"object": [
    {"type": "person",
     "link": {
                "xlink:type": "locator",
                "xlink:href": "http://rest-test.db.ripe.net/test/person/LP1-TEST"
            },
     "source": {"id": "test"},
     "primary-key": { "attribute": [{ "name": "nic-hdl", "value": "LP1-TEST" }] },
     "attributes": { "attribute": [ ... ] },
     "tags": { "tag": [] }
   }
]
```

***

* <a id="tags">**Tags**</a>: set of _tag_
 * Tag: extra data about a particular object in the RIPE database. Consists of _id_ - the name of the tag, and _data_

```xml
<tags>
    <tag id="..." data="..."/>
    ...
</tags>
```
```json
"tags": {
    "tag": [ {"id": "...", "data": "..."}, ...]
}
```

***

* <a id="geolocation">**Geolocation-attributes**</a>: extra information for inetnum / inet6num RPSL objects.
 * Location: a link (see Link) to the inet(6)num and a longitude latitude value
 * Language: a link (see Link) to the inet(6)num and an ISO 639-1 language code

```xml
<geolocation-attributes>
    <location value="52.375599 4.899902">
        <link xlink:type="locator" xlink:href="..."/>
    </location>
</geolocation-attributes>
```
```json
"geolocation-attributes": {
    "location": [{"value": "52.375599 4.899902", "link": {"xlink:type": "locator", "xlink:href": "..."}}]
}
```

***

* <a id="sources">**Sources**</a>: a set of available _source_ for the RIPE database
 * Source: _name_, _id_
 * Valid values: RIPE, TEST

```xml
<sources>
    <source name="RIPE" id="ripe"/>
    <source name="TEST" id="test"/>
</sources>
```
```json
"sources" : {
    "source" : [ {"name" : "RIPE", "id" : "ripe"}, {"name" : "TEST","id" : "test"} ]
}
```

***

* <a id="grs-sources">**Grs-sources**</a>: a set of available _grs-source_ for the RIPE database
 * Source: _name_, _id_ and _grs-id_
 * Valid Values: AFRINIC-GRS, APNIC-GRS, ARIN-GRS, JPIRR-GRS, LACNIC-GRS, RADB-GRS
```xml
<grs-sources>
    <source name="APNIC-GRS" id="apnic-grs" grs-id="apnic-grs"/>
</grs-sources>
```
```json
"grs-sources" : {
    "source" : [ {"name" : "APNIC-GRS", "id" : "apnic-grs", "grs-id" : "apnic-grs"} ]
}
```

***

* <a id="versions">**Versions**</a>: enumeration of the changes of a particular object. Will only be in the [versions](Whois-Rest-api-versions) response payload. Consists of _type_ (see Type), _key_ (see Primary key) and _version_.
 * Version: information about a particular version of the object. It can either be _deleted_, in which case there's only a date, or show information about the revision.

```xml
<versions type="aut-num" key="...">
    <version>
        <revision>1</revision>
        <date>2013-08-27 11:23</date>
        <operation>ADD/UPD</operation>
    </version>
</versions>
```

```json
"versions" : {
    "type" : "aut-num",
    "key" : "...",
    "version" : [ {
        "deleted" : null,
        "revision" : 1,
        "date" : "2013-08-27 11:26",
        "operation" : "ADD/UPD"
    } ]
}
```

***

* <a id="errormessages">Error messages</a>: A set of _errormessage_ containing information about the performed operation. A message concerns the operation, an object of the operation, or an attribute of an object. It has a severity (Error, Warning, Info), a text description and a set of arguments supplied to the operation.

```xml
<errormessages>
    <errormessage severity="..." text="...">
       <args value="..."/>
       <!--...more "args" elements...-->
    </errormessage>
    <!--...more "errormessage" elements...-->
</errormessages>
```

```json
 "errormessages" : {
     "errormessage" : [ {
         "severity" : "...",
         "text" : "...",
         "args" : [ ]
        } ]
  }
```

Example XML error response:
```xml
<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<whois-resources xmlns:xlink="http://www.w3.org/1999/xlink">
<link xlink:type="locator" xlink:href="http://rest.db.ripe.net/invalid/person/TP1-RIPE"/>
<errormessages>
    <errormessage severity="Error" text="Invalid source '%s'">
        <args value="invalid"/>
    </errormessage>
</errormessages>
<terms-and-conditions xlink:type="locator" xlink:href="http://www.ripe.net/db/support/db-terms-conditions.pdf"/>
</whois-resources>
```

Example JSON error response:
```json
{
  "link" : {
    "type" : "locator",
    "href" : "http://rest.db.ripe.net/invalid/person/TP1-RIPE"
  },
  "errormessages" : {
    "errormessage" : [ {
      "severity" : "Error",
      "text" : "Invalid source '%s'",
      "args" : [ {
        "value" : "invalid"
      } ]
    } ]
  },
  "terms-and-conditions" : {
    "type" : "locator",
    "href" : "http://www.ripe.net/db/support/db-terms-conditions.pdf"
  }
}
```

## Data Types

* Inverse Attribute
 * One of: abuse-c, abuse-mailbox, admin-c, auth, author, ds-rdata, fingerprint, form, ifaddr, irt-nfy, local-as, mbrs-by-ref, member-of, mnt-by, mnt-domains, mnt-irt, mnt-lower, mnt-nfy, mnt-ref, mnt-routes, notify, nserver, org, origin, person, ping-hdl, ref-nfy, tech-c, upd-to, zone-c.
* Object Type
 * One of: as-block, as-set, aut-num, domain, filter-set, inet6num, inetnum, inet-rtr, irt, key-cert, mntner, organisation, peering-set, person, poem, poetic-form, role, route, route6, route-set, rtr-set.
* Severity
 * One of: Error, Warning, Info.
* Source
 * One of: RIPE, TEST, or a GRS source (AFRINIC-GRS, APNIC-GRS, ARIN-GRS, JPIRR-GRS, LACNIC-GRS, RADB-GRS, RIPE-GRS).
