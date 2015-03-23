### Introduction

Welcome to the RIPE Database REST API documentation.

For more information about the REST paradigm, see http://en.wikipedia.org/wiki/Representational_state_transfer.

If you used the old (beta) API, consider reading the [migration guide for old API users](WHOIS REST API Migration Guide).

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

The client should specify the desired response format using the `Accept:` header in the HTTP request. If unspecified, the response defaults to XML. The HTTP response will include a `Content-Type:` header, and the response body will be encoded in the requested format.

The possible values that you can specify for the Accept header are:

* `application/xml` for XML
* `application/json` for JSON

Clients can also append an extension of `.xml` or `.json` to the request URL instead of setting an `Accept:` header. The server will return a response in the appropriate format for that given extension.

### Status Codes

Client applications should use the HTTP status code to detect the result of an operation. Any error messages will be includes in the response body (see below).

Possible reasons for various HTTP status codes are as follows:

HTTP Status Code | Cause
--- | ---
Bad Request (400) | The service is unable to understand and process the request.
Forbidden (403) | Query limit exceeded.
Not Found (404) | No results were found (on a search request), or object specified in URI does not exist.
Conflict (409) | Integrity constraint was violated (e.g. when creating, object already exists).
Internal Server Error (500) | The server encountered an unexpected condition which prevented it from fulfilling the request.

### Error Response

If the request fails, any error messages will be returned in the response body, using the requested Accept format (XML or JSON). This element will not be included on a successful response.

For more details, see [Whois Resources](WHOIS-REST-API-WhoisResources).

### Response Encoding

Please take into account the following points to avoid unexpected encoding behaviour:
* The database currently supports latin1_swedish_ci collation. It is supposed to support all ISO/IEC_8859-1 character set (http://en.wikipedia.org/wiki/ISO/IEC_8859-1). This includes the basic and also extended ASCII characters (e.g. Å, ç etc.)
* If input is UTF-8, then the characters are converted to ISO-8859-1, and if this is not successful, question marks are in place of unsupported characters. 
Unrecognised encodings that cannot be converted to latin1 will result in unsuccessful operation.
* In general, in successful create/update operations, in every interface, the response object will **NOT** be the object in the database, but the input object instead. This means that if some characters where converted, or if some generated attributes where automatically updated by the system, the only way for the client to see them, is with a follow-up query. This is the trade-off for increased performance in updates.
* The response is in UTF-8.


Remaining issues:
* When non latin1 characters are converted to ‘?’, a warning is NOT included in the response. This will be added in one of the next releases.
* Updates using REST, follow the above rules. However if the input is in latin1 (not UTF8) and contains characters that belong to the extended ASCII charset, (e.g.  Å, ç) then the update fails. This is because of a limitation of the jersey library we use to handle the updates. Until this is fixed, you can use UTF8 encoding for the latin1 charset, or use the basic ASCII characters in the object content or use Syncupdates.

### Environments

The RIPE database is available via the URL:

`http://rest.db.ripe.net/ripe`

The TEST database is available via the URL:

`http://rest-test.db.ripe.net/test`

### Data Model

See [Whois Resources](WHOIS-REST-API-WhoisResources).


### Update latency

It could take up to 10 seconds before an update becomes visible for lookup or search operations. For non-hierarchical object types (person, role, organisation, ....), the typical latency is less than 1 second. For hierarchical object types (inet(6)num, route(6), domain), it is about 3-5 seconds on average, up to 10 seconds maximum.

A way to work around this is limitation is to rely on the response of the the muting operation in REST API (PUT, POST, DELETE). These all return the object as it appears in the database in their response body after the successful update. This object is never filtered or altered in any way.