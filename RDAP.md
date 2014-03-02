### WEIRDS

* The URL for the IETF WEIRDS working group is:  https://wiki.tools.ietf.org/wg/weirds/

### RIPE RDAP Implementation

* A beta implementation is available at: http://rdap.db.ripe.net
 * For example, http://rdap.db.ripe.net/ip/193.0.0.1

### Open Questions

* How will search support for reverse domains be specified? Discussion at the moment is around forward domains.
 * Return closest match (encompassing domain).
* Which format should be used for the lang property? The draft-json-response-04 document mentions a language identifier as described by [RFC5646], but this appears to allow either 2 or 3 letter language codes.
 * How does lang attribute in RPSL map to LANG in RDAP?
 * Can there be multiple lang properties? Possible to have multiple language attributes in RPSL.
* draft-ietf-weirds-json-response-04 section 9.3 Roles define a "tech" role, but the examples in the same document use "technical"? Which word is correct?
* Should we use IANA data instead of GRS delegated stats data as a canonical source of which region a resource is in? There have been errors in delegated stats, some for extended periods of time.
 * However, we have confirmed there are currently no resource overlaps between GRS delegated stats.
 * TODO: compare NRO website stats with GRS delegated stats
* What is the difference between tech-c and zone-c in a domain object? Are they being used differently - do we need to separate them.

### Closed Questions

* Q. Media type "application/rdap+json" is not defined in draft-ietf-weirds-using-http-07, just a reference in the examples (removed from section 4.1).
 * A. Draft documents will be updated with this definition later.

### Open Issues

* TODO: how to handle invalid URLs - will normally be caught by Jetty or Jersey - we need to intercept and send a JSON error response (if including body).
 * Do we need to create a separate JettyBootstrap for the rdap servlet on a separate port, and intercept all requests?
* TODO: For 301 Moved Permanently add new URL to Location header, not Content-location header.
* TODO: define base URLs for other RIRs (including scheme name).
* TODO: what to do with as blocks? Should we return 404 even if the range is allocated but the number is not yet assigned?
* TODO: what to do with single as numbers - set the start and end addresses - treat it as a range with a single number.
* TODO: we should not be returning 0/0 for an ip request, but instead the most accurate resource range, or redirect to another RIR.
 * Server returns ::/0 object for :://128 query.
* TODO: what is the correct way to return addresses in vCard format?
 * how to handle multi-line address attributes (add as label)?
 * treat as unstructured data, with vcard value null/empty ?
 * vCard spec mentions setting the value to an array of empty strings (add reference).
* Entity not found 404 response format is in text/html, should be JSON error response.
 * Example: https://rdap.db.ripe.net/entity/XXX
* Content-Type and Content-Length headers are set in a 301 redirect response.
 * Content-Length is zero so not an error, but still should remove both if not needed.
 * Should we include body text in a 301 response (plain text or JSON), as explanatory text, e.g. "Redirecting request for entity AA1-TEST to APNIC"?
* Include a JSON error response for requests with an invalid syntax.
 * TODO: currently return plaintext body "Invalid syntax" but content-type is JSON.
 * 400 Bad Request error with application/rdap+json content-type doesn't actually contain JSON.
* Remove syntax checking for entities, do not return bad request?
 * Syntax format may differ between RIRs, allow for that (return 404 or 301, not 400).
* Server returns 400 Bad Request for domain name queries (except in-addr.arpa domains) because it doesn't support them. The correct return code would be 404.
 * Also the response body "RIPE NCC does not support forward domain queries." needs to be JSON.
* Server doesn't implement /help (returns 404 not found).
* Request for /unknown/xyz returns HTML 
* nameserver - not supported, returns 404 - should return JSON not HTML
* Start and end IPv4 address format is incorrect (should not include prefix length)
* Start and end IPv6 address format is incorrect (should not include prefix length)
* Invalid /ip/xyz - invalid syntax
* /ip/1.2.3.4//32 - should be 400 - Bad Request, not 200 OK 
 * :://128 same issue
* as-number 64001 - should be JSON response, not HTML 404.