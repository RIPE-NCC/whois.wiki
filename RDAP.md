_This page is for documenting what we have implemented, and what we haven't._

### Status

| Feature        | Status        |
| -------------- |:-------------:|
| Domains        |  |
| Nameservers    |  Done (always returns 404) |
| Entities       |  |
| IP             |  |
| AS Numbers     |  |
| Redirections   |               |
| Error responses|               |



### In Progress

General:
* remarks - will be populated only by the rpsl attibute _descr_. 
* events - will be populated only by timestamp from the last table. Hence EventActor will always be empty. EventActions _transfer_ and _expiration_ currently not used.
* entities as part of major object type will only return the abuse contact (if found). Abuse contacts will only be looked for if the major object is ip or autnum.
* The first listed language of inet(6)num/organisation will be used as the rdap language field. 
* Request to /rdap/ will redirect to /rdap-doc/ with documentation in HTML.

For the IP object type:
* parentHandle - on hold, will be implemented at a later stage.
* links, rel=up - also on hold, will be implemented at the same time as parentHandle.

For the Autnum object type:
* return 404 when no exact match is found.
* as-block is not to be used for this object type, start and end addresses will not be set at all.

For the Entity object type:
* rpsl query looks for a person, role or organisation object.

### Open Questions

* How will search support for reverse domains be specified? Discussion at the moment is around forward domains.
* Which format should be used for the lang property? The draft-json-response-04 document mentions a language identifier as described by [RFC5646], but this appears to allow either 2 or 3 letter language codes.
* Can there be multiple lang properties? Possible to have multiple language attributes in RPSL.
* Media type "application/rdap+json" is not defined in draft-ietf-weirds-using-http-07, just a reference in the examples (removed from section 4.1).
* draft-ietf-weirds-json-response-04 section 9.3 Roles define a "tech" role, but the examples in the same document use "technical"? Which word is correct?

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
  <tr><td>5.1</td><td><b>RDAP Conformance:</b>returns "rdap_level_0" with no custom extensions.</td></tr>
  <tr><td>5.2</td><td><b>Links:</b>
<ul>
<li>TODO: ip parent link.</li>
<li>TODO: notices rel and href empty values.</li> 
<li>TODO: ip self value and href values.</li>
</ul>
</td></tr>
  <tr><td>5.3</td><td><b>Notices:</b>
<ul>
<li>TODO: empty title and description.</li>
<li>TODO: need to have a self link in notices?</li> 
<li>TODO: no terms of use under notices.</li>
<li>TODO: do we need to state which source result came from? (Always RIPE).</li>
</ul>
</td></tr>
  <tr><td>5.3</td><td><b>Remarks:</b> 
<ul>
<li>populated from descr attributes in aut-num, inetnum, inet6num, organisation, domain objects. </li>
<li>The remarks attribute in person and role objects are ignored, as they depend on context within the object.</li>
</ul>
</td></tr>
  <tr><td>5.4</td><td><b>Language:</b>
<ul>
<li>populated from language: attribute in inetnum, inet6num objects.</li>
<li>TODO: need to support multiple language attributes in object.</li>
<li>TODO: need to support language attribute in organisation.</li>
</ul>
</td></tr>
  <tr><td>5.5</td><td><b>Event:</b>
<ul>
<li>return a single event with last updated date from database (not read from the object itself).</li>
<li>TODO: eventActor for last updated date is empty.</li>
</ul>
</td></tr>
  <tr><td>5.6</td><td><b>Status:</b> Not currently set</td></tr>
  <tr><td>5.7</td><td><b>Port 43:</b> Set for all RDAP object types to whois.ripe.net.</td></tr>
  <tr><td>5.8</td><td><b>Public IDs:</b> not implemented</td></tr>
  <tr><td>5.9</td><td><b>An Example:</b> tested that implementation works as per example, with the following differences:
<ul>
<li>handle is resource key (in range format), and not XXXX-RIR</li>
<li>startAddress and endAddress include prefix length</li>
<li>parentHandle is not populated</li>
</ul>
</td></tr>
  <tr><td>6</td><td><b>Object Classes</b></td></tr>
  <tr><td>6.1</td><td><b>The Entity Object Class:</b> roles, publicIds and asEventActor left out</td></tr>
  <tr><td>6.2</td><td><b>The Nameserver Object Class:</b> not implemented.</td></tr>
  <tr><td>6.3</td><td><b>The Domain Object Class:</b> unicodeName, variants and publicIds left out</td></tr>
  <tr><td>6.4</td><td><b>The IP Network Object Class:</b> "type" is set to value of status attribute. For parentHandle, see above</td></tr>
  <tr><td>6.5</td><td><b>Autonomous System Number Entity Object Class:</b> 
<ul>
<li>TODO: "type" is hardcoded to "DIRECT ALLOCATION", should this field be set?</li>
<li>TODO: whois-formatted response (including comments) to autnum request with invalid key ("/rdap/autnum/AS123")</li>
<li>TODO: -startAutnum and endAutnum, see above, country left out</li>
</ul>
</td></tr>
  <tr><td>7</td><td><b>Error response body</b></td></tr>
  <tr><td>8</td><td><b>Responding to help queries</b></td></tr>
  <tr><td>9</td><td><b>IANA Considerations</b></td></tr>
  <tr><td>9.1</td><td><b>Status:</b> not currently used.</td></tr>
  <tr><td>9.2</td><td><b>Event Actions</b></td></tr>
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
  <tr><td>9.4</td><td><b>Variant Relations:</b> not currently set.</td></tr>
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

#### draft-ietf-weirds-object-inventory-00

#### draft-ietf-weirds-rdap-query-05

#### draft-ietf-weirds-redirects-02

#### draft-ietf-weirds-rdap-sec-04

#### draft-ietf-weirds-using-http-07

<table>
  <tr><th><b> Section </b></th><th><b>Implementation</b></th></tr>
  <tr><td>1</td><td><b>Introduction</b></td></tr>
  <tr><td>2</td><td><b>Terminology</b></td></tr>
  <tr><td>3</td><td><b>Design Intents</b></td></tr>
  <tr><td>4</td><td><b>Queries</b></td></tr>
  <tr><td>4.1</td><td><b>Accept Header:</b>
<ul>
<li>Previous reference to application/rdap+json has been removed, we support this content-type in the Accept request header, and will return it in the Content-type response header (if specified in the request).</li>
<li>We also support the application/json content type.</li>
<li>TODO: application/json is returned by default, is this correct?</li>
</ul>
 </td></tr>
  <tr><td>4.2</td><td><b>Query Parameters</b></td></tr>
  <tr><td>5</td><td><b>Types of HTTP Response</b></td></tr>
  <tr><td>5.1</td><td><b>Positive Answers</b></td></tr>
  <tr><td>5.2</td><td><b>Redirects</b></td></tr>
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