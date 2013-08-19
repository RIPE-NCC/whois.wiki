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
* [versions](Whois-rest-api-versions)

<a id="objects"></a>An example of the objects component:
```json
"objects": {                                                                                 
    "object": {                                                                              
        "type": "person",                                                                    
        "link": {
            "xlink:type": "locator",
            "xlink:href": "http://rest-test.db.ripe.net/lookup/test/person/TP1-TEST"
        },                                                                                   
        "source": {
            "id": "test"
        },                                                                                   
        "primary-key": {                                                                     
            "attribute": [                                                                   
                {
                    "name": "nic-hdl",
                    "value": "TP1-TEST"
                }                                                                           
            ]                                                                                
        },                                                                                   
        "attributes": {                                                                      
            "attribute": [                                                                   
                    {
                        "name": "nic-hdl",
                        "value": "TP1-TEST"
                    },
                    {
                        "link": {
                            "xlink:type": "locator",
                            "xlink:href": "http://rest-test.db.ripe.net/lookup/test/mntner/OWNER-MNT"
                        },
                        "name": "mnt-by",
                        "value": "OWNER-MNT",
                        "referenced-type": "mntner"
                    },
                    {
                        "name": "source",
                        "value": "TEST",
                        "comment": "Filtered"
                    }                                                                                                                                    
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