# Postman Test Requests

## Add Booking

Method: `POST`

URL:

```text
http://localhost:8080/api/bookings
```

Body type: `raw` -> `JSON`

```json
{
  "bookingId": "B101",
  "name": "Poojitha",
  "date": "2026-05-02",
  "status": "CONFIRMED",
  "email": "poojitha@example.com",
  "amount": 2500.0
}
```

## Delete Booking

Method: `DELETE`

URL:

```text
http://localhost:8080/api/bookings/B101
```

## View All Bookings

Method: `GET`

URL:

```text
http://localhost:8080/api/bookings
```

