# Full Stack Application Development Lab Exam Codes

This folder contains code for both practical questions.

## Question 1: Hibernate HQL Movie Project

Project folder: `q1-hibernate-hql-movie`

Features:
- Maven Hibernate project.
- `Movie` entity with `id`, `name`, `releaseDate`, `status`, `genre`, and `rating`.
- Inserts movie records using persistent objects.
- Updates movie `name` and `status` by `id` using HQL with positional parameters.
- Database name: `feadexam`.
- Package name: `com.klef.fead.exam`.

Run:

```bash
cd q1-hibernate-hql-movie
mvn clean compile exec:java
```

## Question 2: Spring Boot Booking API

Project folder: `q2-springboot-booking-api`

Features:
- Spring Boot REST API using JPA.
- `Booking` entity with manually provided non-null `bookingId`.
- POST API to add booking.
- DELETE API to delete booking by id.
- Database name: `fsdexam`.
- Package name: `com.klef.fsd.exam`.

Run:

```bash
cd q2-springboot-booking-api
mvn spring-boot:run
```

Test with Postman:
- `POST http://localhost:8080/api/bookings`
- `DELETE http://localhost:8080/api/bookings/B101`

