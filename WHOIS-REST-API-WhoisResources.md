## Description

When returning data, it is done in a uniform format to avoid needless repetition.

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
        <source>...</source>
        <source>...</source>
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
* [objects](#objects)
* [sources](#sources) 
* [grs-sources](#grs-sources)
* [geo-location](WHOIS-REST-API-Geolocation)
* [versions](#versions)

<a id="objects"></a>An example of the objects component:
```json
"objects": {                                                                                 
    "object": {                                                                              
        "type": "person",                                                                    
        "link": {},                                                                                   
        "source": {},                                                                                   
        "primary-key": {                                                                     
            "attribute": [                                                                   
                {}                                                                            
            ]                                                                                
        },                                                                                   
        "attributes": {                                                                      
            "attribute": [                                                                   
                {}                                                                                                                                     
            ]                                                                                
        },                                                                                   
        "tags": {                                                                            
            "tag": []                                                                        
        }                                                                                    
    }                                                                                        
}                                                                                            
```

<a id="sources"></a>An example of the sources component:
```json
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
    }
```

<a id="sources"></a>An example of the grs-sources component:
```json
    "grs-sources": {
        "source": [
           {
                "name": "TEST-GRS",
                "id": "test-grs",
                "grs-id": "test-grs"
           }
        ]
    }
```

<a id="versions"></a>An example of the versions component, only applicable for a /versions/{key} request:
```json
"versions": {
    "type": "aut-num",
    "key": "ASXXX",
    "version": [
        {
            "deleted": "2013-08-19 10:41"
        },
        {
            "deleted": null,
            "revision": 1,
            "date": "2013-08-19 10:42",
            "operation": "ADD/UPD"
        }
    ]
}
```