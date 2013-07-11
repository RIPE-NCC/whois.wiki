_This page is for documenting what we have implemented, and what we haven't._

General:
* remarks - will be populated only by the rpsl attibute _descr_. 
* events - will be populated only by the result from --list-versions. Hence EventActor will always be empty. EventActions _transfer_ and _expiration_ currently not used.

For the IP object type:
* parentHandle - on hold, will be implemented at a later stage.
* links, rel=up - also on hold, will be implemented at the same time as parentHandle.


For the Autnum object type:
* return 404 when no exact match is found.
* as-block is not to be used for this object type, start and end addresses will not be set.


For entities, both as part of other objects and as the object type:
* nothing related to person / role objects will be returned. Exception for abuse-c who will always be returned.
