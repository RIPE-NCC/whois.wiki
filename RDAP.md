_This page is for documenting what we have implemented, and what we haven't._

### Status

| Feature        | Status        |
| -------------- |:-------------:|
| Domains        |  unicodeName, variants, publicIds and status left out |
| Nameservers    |  Done (always returns 404) |
| Entities       |  roles, publicIds, asEventActor and status left out |
| IP             |  parentHandle, see below and status left out |
| AS Numbers     |  startAutnum and endAutnum not set on purpose, status and country left out |
|                |               |
| Redirections   |               |
| Error responses|               |



### In Progress

General:
* remarks - will be populated only by the rpsl attibute _descr_. 
* events - will be populated only by timestamp from the last table. Hence EventActor will always be empty. EventActions _transfer_ and _expiration_ currently not used.
* entities as part of major object type will only return the abuse contact (if found). Abuse contacts will only be looked for if the major object is ip or autnum.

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

### Conformance

This section describes the implementations conformance with the draft RFC documents.

|dog | bird | cat
----|------|----
foo | foo  | foo
bar | bar  ||
baz | baz  | baz



Header 1 | Header  2| Header 2 |
 ------------ | :-----------: | -----------: |
Content 1      |          *Spanning Cell*        ||
Content  2     |   **Cell Bold**    |         Cell |
New section   |     More      |         Data |
And more      |            And more          