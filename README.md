# Account Service

Simple Spring Boot account service using H2 in-memory database.

## Features

- Create customer accounts
- Retrieve customer account details by customer number
- Seeded H2 data on startup
- Validation for required request fields

## Default seeded customer

- Name: Bruce Apos
- Email: bobapos420@gmail.com
- Mobile: 09991236789
- Customer Number: 10000010
- Address1: Pasig
- Address2: Bambang

## Running

Use Maven wrapper from the project root:

```sh
./mvnw clean package
java -jar target/account-0.0.1-SNAPSHOT.jar
```

## API Endpoints

- `POST /api/v1/account`
  - Create a new customer account
- `GET /api/v1/account/{customerNumber}`
  - Retrieve account details for a customer

## Notes

- H2 is initialized from `src/main/resources/data.sql`
- The default `GET` customer number is `10000010`
- If a customer is not found, the response returns only `transactionStatusCode` and `transactionStatusDescription`
