The delete service deletes a single object from the database.

#### Resources

* `http://rest.db.ripe.net/delete`
* `https://rest.db.ripe.net/delete`
* `http://rest-test.db.ripe.net/delete`
* `https://rest-test.db.ripe.net/delete`

#### Method: DELETE

#### URI Format: /delete/{objectType}/{key}?password={password}...&reason={reason}

#### URI Parameters

|name|description|
|----|-----------|
|objectType|object type.|
|key|Requested RPSL Object primary key.|

### Query Parameters

|name|description|
|----|-----------|
|password|Password for maintainer authentication (one or more values). Mandatory.|
|reason|Reason for deleting given object. Optional.|

#### Request Body

The HTTP request body must be empty.

#### Response Body

Response body is empty.

#### Status Codes
|code|description|
|----|-----------|
|204|Successful delete.|
|400|Bad request - invalid syntax for object type or key.|
|401|Incorrect password.|
|404|Object not found.|

### Examples

Example Request:
```
curl -X DELETE https://rest.db.ripe.net/delete/ripe/person/pp1-ripe?password=123
```