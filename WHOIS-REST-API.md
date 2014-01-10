### Introduction

Welcome to the RIPE Database REST API documentation.

For more information about the REST paradigm, see http://en.wikipedia.org/wiki/Representational_state_transfer.

If you used the old API, consider reading the [migration guide for old API users](WHOIS REST API Migration Guide).

All the services are accessible via HTTPS, and HTTP may only be used for lookups.

Use of the Whois REST API is governed by the RIPE Database [terms and conditions](http://www.ripe.net/db/support/db-terms-conditions.pdf).

### RESTful URI format

Each object in the RIPE Database has a unique locator URI, in the following format:

`http://rest.db.ripe.net/{source}/{objecttype}/{key}`

Supported methods:

* [POST](WHOIS-REST-API-Create): create
* [GET](WHOIS-REST-API-Lookup): lookup
* [PUT](WHOIS-REST-API-Update): update
* [DELETE](WHOIS-REST-API-Delete): delete

### Additional services

* [search](WHOIS-REST-API-search)
* [metadata](WHOIS-REST-API-metadata)
* [geolocation](WHOIS-REST-API-geolocation)
* [abuse contact](WHOIS-REST-API-abuse-contact)


### Content Negotiation

All services support the standard HTTP/1.1 content negotiation method.

The client should specify the desired response format using the `Accept:` header in the HTTP request. If unspecified, it defaults to XML. The HTTP response will include a `Content-Type:` header, and the response body will be encoded in the requested format.

The possible values that you can specify for the Accept header are:

* `application/xml` for XML
* `application/json` for JSON

Clients can also append an extension of `.xml` or `.json` to the request URL instead of setting an `Accept:` header. The server will return a response in the appropriate format for that given extension.

### Status Codes

Client applications should use the HTTP status code to detect the result of an operation. Any error messages will be includes in the response body (see below).

Possible reasons for various HTTP status codes are as follows:

HTTP Status Code | Cause
--- | ---
Bad Request (400) | The service is unable to understand and process the query.
Forbidden (403) | Query limit exceeded.
Not Found (404) | No results were found on a search request, or an attempt was made to change a non-existent object.
Conflict (409) | The request couldn't be accepted because some integrity constraint was violated.
Internal Server Error (500) | The server encountered an unexpected condition which prevented it from fulfilling the request.

### Error Response (due in next release)

If the request fails, any error messages will be returned in the response body, using the requested Accept format (XML or JSON).

Each error message includes the following information:
* Severity (Error | Warning | Info)
* Text
* (optional) Args (to substitute any arguments in the Text)


Example request (with an invalid source):
```
curl http://rest.db.ripe.net/invalid/person/TP1-RIPE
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

### Environments

The RIPE database is available via the URL:

`http://rest.db.ripe.net/ripe`

The TEST database is available via the URL:

`http://rest-test.db.ripe.net/test`

### Data Model

See [Whois Resources](WHOIS-REST-API-WhoisResources).