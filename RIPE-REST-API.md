Introduction
Welcome to the RIPE Database REST API documentation.

These pages are auto-generated from the source code at compilation time, so should accurately describe the current behaviour of the deployed code.

These REST services are invoked via HTTP requests, using the HTTP method that is most appropriate. The HTTP response contains a status code, some headers and the body data.

All the services are accessible via HTTPS.
As the update services use cleartext passwords for authentication, it is highly recommended to use HTTPS.
Query Services
geolocation
lookup
metadata (list sources)
metadata (object template for given object type)
search
versions
version
The Query Services are REST interfaces that can be used to search for, or directly lookup, RIPE database objects.

Update Services
REST Services
create
modify
update
delete
The Update Services are REST interfaces that you can use to create, update and delete RIPE database objects.

Unlike the other update interfaces (Mail Update and Syncupdates), the Update Services accepts only a single object per request.

Syncupdates
syncupdates
Content Negotiation
All services support the standard HTTP/1.1 content negotiation method.

The client should specify the desired response format using the "Accept" header in the HTTP request. If the response format is not specified, then the default response format will be XML. The HTTP response will include a "Content-Type" header, and the response body will be encoded in the requested format.

The possible values that you can specify for the Accept header are:
"application/xml" or "text/xml" for XML
"application/json" or "text/json" for JSON
Clients can also append an extension of .xml or .json to the request URL instead of setting an Accept header. The server will return a response in the appropriate format for that given extension.
Status Codes
In compliance with the REST paradigm any error information is returned in the form of a standard HTTP response with an HTTP status code describing the error and a plain-text body message describing the error.

Client applications should use the HTTP status code to detect the result of an operation. Any error message text is intended as a description only, and may change at any time.

Possible reasons for various HTTP status codes are as follows:

HTTP Status Code	Cause
Bad Request (400)	The service is unable to understand and process the query.
Forbidden (403)	Query limit exceeded.
Not Found (404)	No results were found on a search request, or an attempt was made to change a non-existant object.
Conflict (409)	The request couldn't be accepted because some integrity constraint was violated.
Internal Server Error (500)	The server encountered an unexpected condition which prevented it from fulfilling the request.
A complete list of HTTP status codes is available here: http://www.iana.org/assignments/http-status-codes .

REST Resources
This API supports a Representational State Transfer (REST) model for accessing a set of resources through a fixed set of operations. The following resources are accessible through the RESTful model:

/create
/delete/{objectType}/{key}
/geolocation
/lookup/{source}/{objectType}/{key}
/metadata/sources
/metadata/templates/{objectType}
/modify/{objectType}/{key}
/search
/syncupdates/{source}
/update/{objectType}/{key}
/version/{version}/{key}
/versions/{key}
There is also a WADL document describing the REST API.