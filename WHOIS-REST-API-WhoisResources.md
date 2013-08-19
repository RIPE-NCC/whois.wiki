## Description

When returning data, it is done in a uniform format to avoid repetition.

```xml
<?xml version="1.0" encoding="UTF-8"?>
<whois-resources service="...">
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
    <grs-sources>
        <source name="..." id="..." grs-id="..."/>
        <source name="..." id="..." grs-id="..."> <!--...--> </source>
        <!--...more "source" elements...-->
    </grs-sources>
    <geolocation-attributes>...</geolocation-attributes>
    <versions>...</versions>
</whois-resources>
```
```json
{
    "service": "...",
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
    "grs-sources": {
        "source": [
            { },
            { }
        ]
    },
    "geolocation-attributes": { },
    "versions": { }
}
```
Components:
* [link](#link)
* [parameters](#parameters)
* [objects](#objects) 
* [sources](#sources) 
* [grs-sources](#grs-sources)
* [geolocation-attributes](#geolocation)
* [versions](#versions) 

* <a id="link">Link</a>: pointer to the resource<br>

* <a id="parameters">Parameters</a>: part of a search response, indicating which query flags were used.<br>
Inverse-lookup: wraps a set of _inverse-attribute_<br>
Inverse-attribute: _value_ of an inverse query flag<br>
Type-filters: wraps a set of _type-filter_<br>
Type-filter: _id_ = the RPSL object type to limit the search to<br>
Flags: wraps a set of _flag_<br>
Flag: the _value_ of a query flag<br>
Query-strings: wraps a set of _query-string_<br>
Query-string: the _value_ of the query string<br>
Sources: wraps a set of _source_<br>
Source: _id_ of RIPE database source<br> 

* <a id="objects">Objects</a>: a set of (RPSL-) _object_ representations.
 * Type: the RPSL object type<br>
 * Link: see above<br>
 * Source: indication of which RIPE source object is registered in<br>
 * Primary-key: searchable key in the RIPE database<br>
 * Attributes: set of _attribute_ describing the RPSL object<br>
 * Attribute: can be divided by mandatory:
  * name, value <br>and non-mandatory:
  * link (see Link), referenced-type: used to describe pointer to resource where _referenced-type_ is the RIPE object type.
  * comment
* Object: an array of RPSL objects. Contained within [Objects](#objects).

* Tags: set of _tag_<br>
 * Tag: extra data about a particular object in the RIPE database. Consists of _id_ - the name of the tag, and _data_<br>

* <a id="geolocation">Geolocation-attributes</a> extra information for inetnum / inet6num RPSL objects.<br>
 * Location: a link (see Link) to the inet(6)num and a longitude latitude value<br>
 * Language: a link (see Link) to the inet(6)num and an ISO 639-1 language code<br>

* <a id="sources">Sources</a>: a set of available _source_ for the RIPE database<br>
 * <a id="grs-sources">Grs-sources</a>: a set of available _grs-source_ for the RIPE database<br>
 * Source: _name_, _id_ and when applicable, _grs-id_ <br>

* <a id="versions">Versions</a> enumeration of the changes of a particular object. Will only be in the [versions](Whois-Rest-api-versions) response payload. Consists of _type_ (see Type), _key_ (see Primary key) and _version_.
 * Version: information about a particular version of the object. It can either be _deleted_, in which case there's only a date, or show information about the revision.<br>
