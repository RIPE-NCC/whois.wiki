_This page is for documenting what we have implemented, and what we haven't._

### In Progress

* Request to /rdap/ will redirect to /rdap-doc/ containing documentation in HTML format.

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
* TODO: what is the correct way to return addresses in vCard format?
 * how to handle multi-line address attributes (add as label)?
 * treat as unstructured data, with vcard value null/empty ?
 * vCard spec mentions setting the value to an array of empty strings (add reference).
* Entity not found 404 response format is in text/html, should be JSON error response.
 * Example: https://rdap.db.ripe.net/rdap/entity/XXX
* Content-Type and Content-Length headers are set in a 301 redirect response.
 * Content-Length is zero so not an error, but still should remove both if not needed.
 * Should we include body text in a 301 response (plain text or JSON), as explanatory text, e.g. "Redirecting request for entity AA1-TEST to APNIC"?
* Include a JSON error response for requests with an invalid syntax.
 * TODO: currently return plaintext body "Invalid syntax" but content-type is JSON.
* Remove syntax checking for entities, do not return bad request? 
 * Syntax format may differ between RIRs, allow for that (return 404 or 301,  not 400).

### Conformance

This section describes the implementations conformance with the draft RFC documents.

#### draft-ietf-weirds-json-response-04

<table>
  <tr><th><b> Section </b></th><th><b>Implementation</b></th></tr>
  <tr><td>1</td><td><b>Introduction</b></td></tr>
  <tr><td>2</td><td><b>Terminology and Definitions</b></td></tr>
  <tr><td>3</td><td><b>Use of JSON</b></td></tr>
  <tr><td>4</td><td><b>Common Data Types</b></td></tr>
  <tr><td>5</td><td><b>Common Data Structures</b></td></tr>
  <tr><td>5.1</td><td><b>RDAP Conformance:</b>
<ul>
<li>returns "rdap_level_0" with no custom extensions.</li>
</ul>
</td></tr>
  <tr><td>5.2</td><td><b>Links:</b>
<ul>
<li>TODO: ip parent link.</li>
</ul>
</td></tr>
  <tr><td>5.3</td><td><b>Notices:</b>
<ul>
<li>TODO: need to have a self link in notices?</li> 
<li>TODO: no terms of use under notices.</li>
<li>TODO: do we need to state which source result came from? (Always RIPE).</li>
</ul>
</td></tr>
  <tr><td>5.3</td><td><b>Remarks:</b> 
<ul>
<li>populated from descr attributes in aut-num, inetnum, inet6num, organisation, domain objects. </li>
<li>The remarks attribute in person and role objects are ignored, as they depend on context within the object.</li>
<li>Links are not supported in Remarks.</li>
</ul>
</td></tr>
  <tr><td>5.4</td><td><b>Language Identifier:</b>
<ul>
<li>populated from language: attribute in inetnum, inet6num, organisation objects.</li>
<li>Only the first listed language will be used as the rdap language field.</li>
<li>TODO: need to support multiple language attributes in object (does spec support multiple languages?).</li>
</ul>
</td></tr>
  <tr><td>5.5</td><td><b>Events:</b>
<ul>
<li>return a single event with last updated date from database (not read from the object itself).</li>
<li>TODO: eventActor for last updated date is empty.</li>
<li>Events are populated only by timestamp from the last table. Hence EventActor will always be empty. EventActions _transfer_ and _expiration_ currently not used.</li>
</ul>
</td></tr>
  <tr><td>5.6</td><td><b>Status:</b> Not implemented</td></tr>
  <tr><td>5.7</td><td><b>Port 43:</b> Set for all RDAP object types to whois.ripe.net.</td></tr>
  <tr><td>5.8</td><td><b>Public IDs:</b> Not implemented</td></tr>
  <tr><td>5.9</td><td><b>An Example:</b> tested (see 6.4 for differences).</td></tr>
  <tr><td>6</td><td><b>Object Classes</b></td></tr>
  <tr><td>6.1</td><td><b>The Entity Object Class:</b> 
<ul>
<li>roles, publicIds and asEventActor not implemented.</li>
<li>vcard: {n,bday,anniversary,gender,lang,title,role,tz} fields not implemented.</li>
<li>vcard: kind field is set to "individual" for person, "group" for role, and "org" for organisation.</li>
<li>vcard address value is null.
<ul><li>This is because the address attributes are unstructured, so is added as a property and not a value.</li></ul>
</li>
<li>Embedded entities are not used (i.e. referenced objects are not included).</li>
<li>Embedded entities will only contain the abuse contact (if found) for an ip or autnum.</li>
<li>Entity object type will return a person, role or organisation object.</li>
</ul>
</td></tr>
  <tr><td>6.2</td><td><b>The Nameserver Object Class:</b> not implemented.</td></tr>
  <tr><td>6.3</td><td><b>The Domain Object Class:</b> 
<ul>
<li>Forward domain objects are not implemented.</li>
<li>unicodeName, variants and publicIds not implemented.</li>
<li>nameservers are populated from each nserver attribute.</li>
<li>secureDNS is populated from ds-rdata attributes.</li>
<li>secureDNS.zoneSigned is not implemented.</li>
<li>secureDNS.delegationSigned is set if a ds-rdata attribute is found.</li>
<li>secureDNS.maxSigLife is not implemented.</li>
<li>secureDNS.dsData is populated from each ds-rdata attribute.</li>
<li>secureDNS.dsData.events are not implemented.</li>
<li>secureDNS.keyData is not implemented.</li>
</ul>
</td></tr>
  <tr><td>6.4</td><td><b>The IP Network Object Class:</b> 
<ul>
<li>"type" is set to value of status attribute.</li>
<li>parentHandle is not implemented.</li>
<li>links, rel=up is not implemented.</li>
<li>handle is resource key (in range format), and not XXXX-RIR</li>
<li>startAddress and endAddress include prefix length</li>
</ul>
</td></tr>
  <tr><td>6.5</td><td><b>Autonomous System Number Entity Object Class:</b> 
<ul>
<li>TODO: "type" is hardcoded to "DIRECT ALLOCATION", should this field be set?</li>
<li>TODO: whois-formatted response (including comments) to autnum request with invalid key ("/rdap/autnum/AS123")</li>
<li>TODO: -startAutnum and endAutnum, see above, country left out</li>
<li>404 response if no exact match is found.</li>
<li>as-block is not to be used for this object type, start and end addresses will not be set at all.</li>
</ul>
</td></tr>
  <tr><td>7</td><td><b>Error response body</b> Not Implemented.</td></tr>
  <tr><td>8</td><td><b>Responding to help queries</b> TODO: Not implemented.</td></tr>
  <tr><td>9</td><td><b>IANA Considerations</b></td></tr>
  <tr><td>9.1</td><td><b>Status:</b> not implemented.</td></tr>
  <tr><td>9.2</td><td><b>Event Actions</b>
<ul>
<li>Only "last changed" action used, set to object last updated date.</li>
</ul>
</td></tr>
  <tr><td>9.3</td><td><b>Roles</b>
<ul>
<li>Role field is empty for Person, Role, Organisation entity objects.</li>
<li>An abuse contact entity will have an "abuse" role.</li>
<li>An mnt-by attribute is mapped to a "registrant" role.</li>
<li>An admin-c attribute is mapped to an "administrative" role.</li>
<li>A tech-c attribute is mapped to a "technical" role.</li>
<li>A zone-c attribute is mapped to a "zone" role (TODO: custom value not defined in RFC).</li>
<li>"billing", "registrar", "reseller", "sponsor", "proxy" roles are not used.</li>
</ul>
  </td></tr>
  <tr><td>9.4</td><td><b>Variant Relations:</b> not implemented.</td></tr>
  <tr><td>10</td><td><b>Security Considerations:</b> TODO: needs code review.</td></tr>
  <tr><td>11</td><td><b>Internationalization Considerations</b></td></tr>
  <tr><td>11.1</td><td><b>Character encoding:</b>TODO: RIPE database is currently ISO-8859 (Latin-1) and not UTF-8</td></tr>
  <tr><td>11.2</td><td><b>URIs and IRIs</b></td></tr>
  <tr><td>11.3</td><td><b>Language tags</b> see section 5.4.</td></tr>
  <tr><td>11.4</td><td><b>Internationalized Domain Names</b> TODO: may not be applicable.</td></tr>
  <tr><td>12</td><td><b>Privacy Considerations:</b> For ip and organisation object types, related objects are not returned, except for abuse contact information. Person and Role entity responses include personal information, but subject to daily limit (as in whois).</td></tr>
  <tr><td>Appendix A</td><td></td></tr>
  <tr><td>Appendix B</td><td></td></tr>
  <tr><td>Appendix C</td><td></td></tr>
</table>

#### TODO: draft-ietf-weirds-json-response-05

<table>
  <tr><th><b> Section </b></th><th><b>Implementation</b></th></tr>
</table>

#### TODO: draft-ietf-weirds-json-response-06

<table>
  <tr><th><b> Section </b></th><th><b>Implementation</b></th></tr>
</table>

#### TODO: draft-ietf-weirds-object-inventory-00

<table>
  <tr><th><b> Section </b></th><th><b>Implementation</b></th></tr>
</table>

#### TODO: draft-ietf-weirds-object-inventory-01

<table>
  <tr><th><b> Section </b></th><th><b>Implementation</b></th></tr>
</table>

#### TODO: draft-ietf-weirds-rdap-query-05

<table>
  <tr><th><b> Section </b></th><th><b>Implementation</b></th></tr>
</table>

#### TODO: draft-ietf-weirds-rdap-query-06

<table>
  <tr><th><b> Section </b></th><th><b>Implementation</b></th></tr>
</table>

#### TODO: draft-ietf-weirds-rdap-query-07

<table>
  <tr><th><b> Section </b></th><th><b>Implementation</b></th></tr>
</table>

#### TODO: draft-ietf-weirds-redirects-02

<table>
  <tr><th><b> Section </b></th><th><b>Implementation</b></th></tr>
</table>

#### draft-ietf-weirds-rdap-sec-04

No relevant changes.

#### draft-ietf-weirds-rdap-sec-05

<table>
  <tr><th><b> Section </b></th><th><b>Implementation</b></th></tr>
  <tr><td>3.1</td><td><b>Authentication</b>
  <ul>
  <li>TODO: Server must support either Basic or Digest authentication over HTTPS (TLS).</li>
  <li>TODO: Optional: support federated authentication mechanisms (OAuth, OpenID, CA-based).</li>
  <li>TODO: consider rate limiting.</li>
  </ul>
  </td></tr>
</table>

#### draft-ietf-weirds-using-http-07

<table>
  <tr><th><b> Section </b></th><th><b>Implementation</b></th></tr>
  <tr><td>1</td><td><b>Introduction</b></td></tr>
  <tr><td>2</td><td><b>Terminology</b></td></tr>
  <tr><td>3</td><td><b>Design Intents</b></td></tr>
  <tr><td>4</td><td><b>Queries</b></td></tr>
  <tr><td>4.1</td><td><b>Accept Header:</b>
<ul>
<li>Both "application/json" and "application/rdap+json" content types are supported.</li>
<li>We always return the content type "application/rdap+json".</li>
<li>If the client sends an accept header "application/json", the response content type will be "application/rdap+json".</li>
</ul>
 </td></tr>
  <tr><td>4.2</td><td><b>Query Parameters</b></td></tr>
  <tr><td>5</td><td><b>Types of HTTP Response</b></td></tr>
  <tr><td>5.1</td><td><b>Positive Answers</b></td></tr>
  <tr><td>5.2</td><td><b>Redirects</b>
  <ul>
  <li>TODO: what is the correct content-type on a 301 redirect (leave it out?)</li>
  </ul>
  </td></tr>
  <tr><td>5.3</td><td><b>Negative Answers</b>
<ul>
<li>TODO: We need to return 404 Not Found if no object found, rather than bad request.</li>
</ul>
  </td></tr>
  <tr><td>5.4</td><td><b>Malformed Queries</b>
<ul>
<li>TODO: We need to test that 400 response code is returned on malformed queries.</li>
</ul>
  </td></tr>
  <tr><td>5.5</td><td><b>Rate Limits</b>
<ul>
<li>A query limit on personal data (person|role) applies, if client hits limit then  429 is returned.</li>
</ul>
  </td></tr>
  <tr><td>5.6</td><td><b>Cross-Origin Resource Sharing</b></td></tr>
  <tr><td>6</td><td><b>Extensibility</b></td></tr>
  <tr><td>7</td><td><b>Security Considerations</b></td></tr>
  <tr><td>8</td><td><b>IANA Considerations</b></td></tr>
</table>

---