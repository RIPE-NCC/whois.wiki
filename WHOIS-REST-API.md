### Introduction

Welcome to the RIPE Database REST API documentation.

For more information about the REST paradigm, see http://en.wikipedia.org/wiki/Representational_state_transfer.

All the services are also accessible via HTTPS. Where sensitive data (e.g. passwords) is involved, HTTPS is recommended but not mandatory.

### RESTful URI format

The following implemented REST operations operate on this format `http://rest.db.ripe.net/{source}/{objecttype}/{key}` :
* [GET](WHOIS-REST-API-Lookup)
* [PUT](WHOIS-REST-API-Update)
* [DELETE](WHOIS-REST-API-Delete)

Additionally, version information can be retrieved at 
* [Versions](WHOIS-REST-API-Versions) - `http://rest.db.ripe.net/{source}/{objecttype}/{key}/versions`
* [Version](WHOIS-REST-API-Version) - `http://rest.db.ripe.net/{source}/{objecttype}/{key}/version/{versionnumber}`

### Services

* [search](WHOIS-REST-API-search)
* [metadata](WHOIS-REST-API-metadata)
* [geolocation](WHOIS-REST-API-geolocation)
* [create](WHOIS-REST-API-create)

The Update Services are REST-like interfaces that you can use to create, update and delete RIPE database objects.

Unlike the other update interfaces (Mail Update and Syncupdates), the Update Services accepts only a single object per request.

### Content Negotiation

All services support the standard HTTP/1.1 content negotiation method.

The client should specify the desired response format using the `Accept:` header in the HTTP request. If unspecified, it defaults to XML. The HTTP response will include a `Content-Type:` header, and the response body will be encoded in the requested format.

The possible values that you can specify for the Accept header are:

* `application/xml` or `text/xml` for XML
* `application/json` or `text/json` for JSON

Clients can also append an extension of `.xml` or `.json` to the request URL instead of setting an `Accept:` header. The server will return a response in the appropriate format for that given extension.

### Status Codes

Client applications should use the HTTP status code to detect the result of an operation. A plain-text error message may be returned on error, however, it is intended as a description only, and may change at any time.

Possible reasons for various HTTP status codes are as follows:

HTTP Status Code | Cause
--- | ---
Bad Request (400) | The service is unable to understand and process the query.
Forbidden (403) | Query limit exceeded.
Not Found (404) | No results were found on a search request, or an attempt was made to change a non-existant object.
Conflict (409) | The request couldn't be accepted because some integrity constraint was violated.
Internal Server Error (500) | The server encountered an unexpected condition which prevented it from fulfilling the request.

### Data Model

[Whois Resources](WHOIS-REST-API-WhoisResources)