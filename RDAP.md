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

| Section | Implementation                                    |
| :-----: | :------------------------------------------------ |
| **1**   | **Introduction** |
| **2**   | **Terminology and Definitions** |
| **3**   | **Use of JSON** |
| **4**   | **Common Data Types** |
| **5**   | **Common Data Structures** |
| **5.1** | **RDAP Conformance:** returns "rdap_level_0" with no custom extensions. |
| **5.2** | **Links:** returns links. TODO: ip parent link. TODO: notices rel and href empty values. TODO: ip self value and href values. |
| **5.3** | **Notices:** returns notices. TODO: empty title and description. TODO: need to have a self link in notices? TODO: fix self link (duplicate ip key) TODO: no terms of use under notices. TODO: do we need to state which source result came from? |
| **5.3** | **Remarks:** populated from descr attributes in aut-num, inetnum, inet6num, organisation, domain objects.  The remarks attribute in person and role objects are ignored, as they depend on context within the object. |
| **5.4** | **Language:** populated from language: attribute in inetnum, inet6num objects. TODO: need to support multiple attributes. TODO: need to support language attribute in organisation. |
| **5.5** | **Event:** return a single event with last updated date from database (not read from the object itself). TODO: eventActor for last updated date is empty. |
| **5.6** | **Status:** Not currently set |
| **5.7** | **Port 43:** set for all rdap object types.| 
| **6**   | **Object Classes**                                |
| **6.1** | **The Entity Object Class** roles, publicIds and asEventActor left out|
| **6.2** | **The Nameserver Object Class**                   |
| **6.3** | **The Domain Object Class** unicodeName, variants and publicIds left out |                  
| **6.4** | **The IP Network Object Class** "type" is set to value of status attribute. For parentHandle, see above  |
| **6.5** | **Autonomous System Number Entity Object Class** -TODO: "type" is hardcoded to "DIRECT ALLOCATION", should this field be set? -TODO: whois-formatted response (including comments) to autnum request with invalid key ("/rdap/autnum/AS123") TODO: -startAutnum and endAutnum, see above, country left out |
| **7**   | **Error response body** |
| **8**   | **Responding to help queries** |
| **9**   | **IANA Considerations** |
| **9.1** | **Status:** Not currently used. |
| **9.2** | **Event Actions** |
| **9.3** | **Roles:** Role field is empty for Person, Role, Organisation entity objects. An abuse contact entity will have an "abuse" role. An mnt-by attribute is mapped to a "registrant" role. An admin-c attribute is mapped to an "administrative" role. A tech-c attribute is mapped to a "technical" role. A zone-c attribute is mapped to a "zone" role (TODO: custom value not defined in RFC). "billing", "registrar", "reseller", "sponsor", "proxy" roles are not used. |
| **9.4** | **Variant Relations** Not currently set|
| **10**  | **Security Considerations:** need code review. |
| **11**  | **Internationalization Considerations** |
| **11.1**| **Character encoding:** TODO: RIPE database is currently ISO-8859 (Latin-1) and not UTF-8 |
| **11.2**| **URIs and IRIs** |
| **11.3**| **Language tags** see section 5.4. |
| **11.4**| **Internationalized Domain Names** TODO: may not be applicable. |
| **12**  | **Privacy Considerations** For ip and organisation object types, related objects are not returned, except for abuse contact information. Person and Role entity responses include personal information, but subject to daily limit (as in whois). |
| **Appendix A** | |
| **Appendix B** | |
| **Appendix C** | |

#### draft-ietf-weirds-object-inventory-00

#### draft-ietf-weirds-rdap-query-05

#### draft-ietf-weirds-redirects-02

#### draft-ietf-weirds-rdap-sec-04

#### draft-ietf-weirds-using-http-07

<table>
  <tr><th><b>Section</b></th><th><b>Implementation</b></th></tr>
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
  <tr><td>5.3</td><td><b>Negative Answers</b>TODO: We need to return 404 Not Found if no object found, rather than bad request.</td></tr>
  <tr><td>5.4</td><td><b>Malformed Queries</b>
<ul>
<li>TODO: We need to test that 400 response code is returned on malformed queries.</li>
</ul>
  </td></tr>
  <tr><td>5.5</td><td><b>Rate Limits</b>A query limit on personal data (person|role) applies, if client hits limit then  429 is returned.</td></tr>
  <tr><td>5.6</td><td><b>Cross-Origin Resource Sharing</b></td></tr>
  <tr><td>6</td><td><b>Extensibility</b></td></tr>
  <tr><td>7</td><td><b>Security Considerations</b></td></tr>
  <tr><td>8</td><td><b>IANA Considerations</b></td></tr>
</table>
---