# Postman Guide: Expense REST API

Base URL: `http://localhost:8080`  
All routes require login. Keep Postman's cookie jar enabled for `localhost`; Spring Security uses the existing browser session and CSRF protection.

## 1. Sign in and obtain a CSRF token

1. Send `GET http://localhost:8080/login`. Postman should retain the `JSESSIONID` cookie. In the HTML response, find the hidden `_csrf` input and copy its `value`.
2. Send `POST http://localhost:8080/login` with **Body → x-www-form-urlencoded**:
   - `email`: your registered email
   - `password`: your password
   - `_csrf`: the value from the login page
3. After login, send `GET http://localhost:8080/home` using the retained cookie. Find the hidden `_csrf` input in the logout form and copy the new value (Spring Security rotates the token after login).
4. For POST, PUT, and DELETE below, use the `JSESSIONID` cookie from Postman and add header `X-CSRF-TOKEN: <copied-token>`. Send JSON bodies as `application/json`.

If the app redirects to login, repeat the sign-in steps. Do not disable CSRF to run these requests.

## 2. List the signed-in user's expenses

```http
GET http://localhost:8080/api/expenses
Accept: application/json
```

Expected: `200 OK` and an array of only the current user's expenses. An empty account gets `[]`.

## 3. Get one expense

```http
GET http://localhost:8080/api/expenses/1
Accept: application/json
```

Expected: `200 OK` and a single expense, or `404 Not Found` if ID 1 does not exist or belongs to another user.

## 4. Create an expense

```http
POST http://localhost:8080/api/expenses
Content-Type: application/json
X-CSRF-TOKEN: <copied-token>
```

Body → raw → JSON:

```json
{
  "title": "Food",
  "amount": 250,
  "category": "Food",
  "date": "2026-11-12",
  "description": "Lunch"
}
```

Expected: `201 Created`, a `Location` header for the new resource, and JSON similar to:

```json
{
  "id": 12,
  "title": "Food",
  "amount": 250.0,
  "category": "Food",
  "date": "2026-11-12",
  "description": "Lunch"
}
```

The server sets ownership from the authenticated session. Do not send `user` or `userId`.

## 5. Update an expense

```http
PUT http://localhost:8080/api/expenses/12
Content-Type: application/json
X-CSRF-TOKEN: <copied-token>
```

Body → raw → JSON (PUT supplies the required editable fields):

```json
{
  "title": "Updated Food Expense",
  "amount": 350,
  "category": "Food",
  "date": "2026-11-12",
  "description": "Dinner"
}
```

Expected: `200 OK` and the updated expense. A missing ID or another user's ID returns `404 Not Found`.

## 6. Delete an expense

```http
DELETE http://localhost:8080/api/expenses/12
X-CSRF-TOKEN: <copied-token>
```

Expected: `204 No Content`. A missing ID or another user's ID returns `404 Not Found`.

## Error responses

- `400 Bad Request`: blank or overlong title/category, missing/nonpositive/non-finite amount, missing date, overlong description, malformed JSON, or invalid date format.
- `401 Unauthorized`: API request without an authenticated session.
- `403 Forbidden`: missing/invalid CSRF token on a write request.
- `404 Not Found`: the expense is missing or is not owned by the signed-in user.

Error response example:

```json
{
  "error": "Invalid request data",
  "details": {
    "amount": "Amount must be greater than zero."
  }
}
```

To verify user isolation, sign in as a second account and request/update/delete the first account's expense ID. It should return 404 and leave that record unchanged.
