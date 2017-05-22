## Description

The RIPE Database REST API uses a uniform format for transferring structured data.

#### XML structure

```xml
<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<abuse-resources xmlns:xlink="http://www.w3.org/1999/xlink" service="abuse-contact">
    <link xlink:type="..." xlink:href="..."/>
    <parameters>...</parameters>
    <abuse-contacts key="..." email="..."/>
    <terms-and-conditions/>
</abuse-resources>
```

Example JSON response:
```json
{
  "service" : "abuse-contact",
  "link" : {
    "type" : ...,
    "href" : ...
  },
  "parameters" : { ... },
  "abuse-contacts" : {
    "key" : "..."
    "email" : "..."
  },
  "terms-and-conditions" : { ...}
}
```