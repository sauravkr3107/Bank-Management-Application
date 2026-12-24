# Bank Management System

A REST API for managing banks, customer accounts and money transfers, built with Java and Spring Boot.

![Java](https://img.shields.io/badge/Java-25-orange) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1-6DB33F) ![PostgreSQL](https://img.shields.io/badge/PostgreSQL-database-4169E1) ![Swagger](https://img.shields.io/badge/OpenAPI-Swagger%20UI-85EA2D)

**[Try the live demo (Swagger UI)](https://bank-management-application-production.up.railway.app/swagger-ui/index.html)** · 26 REST endpoints

## Highlights

- **Transactional fund transfers:** `@Transactional` keeps the debit and credit together, so a failed transfer is rolled back.
- **Business rules in the service layer:** minimum opening balance, unique account numbers, sufficient-funds checks.
- **Consistent error responses:** a global exception handler returns 400, 404, 409 or 500 in one JSON structure.
- **Flexible queries:** search by IFSC, city, PIN code, account type and balance, with pagination and sorting.

## Tech Stack

| Area | Technology |
|---|---|
| Language | Java 25 |
| Framework | Spring Boot 4.1 (Web MVC) |
| Persistence | Spring Data JPA, Hibernate |
| Database | PostgreSQL |
| API docs | springdoc-openapi (Swagger UI) |
| Build | Maven, Lombok |
| Deployment | Railway |

## Architecture

```text
Client  -->  Controller  -->  Service  -->  Repository  -->  PostgreSQL
                                 |
                              errors  -->  GlobalExceptionHandler
```

## Data Model

```text
Bank  1 ---- 1  Address
Bank  1 ---- *  Account
```

`1` means one and `*` means many.

## Business Rules

| Rule | Detail |
|---|---|
| Opening balance | Savings: at least 1000. Current: at least 5000 |
| Account number | Must be unique |
| Bank | IFSC code and contact number must be unique |
| Formats | Contact number: 10 digits. PIN code: 6 digits |
| Deposits and withdrawals | Amount must be positive; no overdrafts |
| Transfers | Accounts must differ, both must exist, funds must be sufficient |
| Deleting a bank | Blocked while it has accounts |

## API Reference

<details>
<summary><b>Banks</b> (9 endpoints)</summary>

| Method | Endpoint | Description |
|---|---|---|
| POST | `/bank` | Create a bank with its address |
| GET | `/bank` | List all banks |
| GET | `/bank/bankId/{bankId}` | Find by ID |
| DELETE | `/bank/bankId/{bankId}` | Delete a bank that has no accounts |
| GET | `/bank/ifsc/{ifsc}` | Find by IFSC code |
| GET | `/bank/contact/{contact}` | Find by contact number |
| GET | `/bank/city/{city}` | Find by city |
| GET | `/bank/address/{addressId}` | Find by address ID |
| GET | `/bank/page/{pageNumber}/{pageSize}/{fieldName}` | Paginate and sort (descending) |

</details>

<details>
<summary><b>Accounts</b> (11 endpoints)</summary>

| Method | Endpoint | Description |
|---|---|---|
| POST | `/account` | Open an account |
| GET | `/account` | List all accounts |
| GET | `/account/accountId/{accountId}` | Find by ID |
| DELETE | `/account/accountId/{accountId}` | Delete an account |
| POST | `/account/accountNumber/{accountNumber}/deposit/{amount}` | Deposit money |
| POST | `/account/accountNumber/{accountNumber}/withdraw/{amount}` | Withdraw money |
| POST | `/account/transfer` | Transfer between two accounts |
| GET | `/account/bankId/{bankId}` | Find by bank |
| GET | `/account/type/{accountType}` | Find by account type |
| GET | `/account/amount/{amount}` | Find balances above an amount |
| GET | `/account/page/{pageNumber}/{pageSize}/{fieldName}` | Paginate and sort (descending) |

</details>

<details>
<summary><b>Addresses</b> (6 endpoints)</summary>

| Method | Endpoint | Description |
|---|---|---|
| GET | `/address/addressId/{addressId}` | Find by ID |
| PATCH | `/address/addressId/{addressId}` | Partially update an address |
| GET | `/address/bankId/{bankId}` | Find by bank ID |
| GET | `/address/city/{city}` | Find by city |
| GET | `/address/city/{city}/street/{street}` | Find by city and street |
| GET | `/address/pincode/{pincode}` | Find by PIN code |

</details>

## Quick Try

1. `POST /bank`
```json
{"bankName": "Demo Bank", "ifsc": "DEMO0001234", "branchName": "BTM Layout", "contact": "9000000001",
  "address": {"street": "1st Main", "city": "Bengaluru", "state": "Karnataka", "pincode": "560076"}}
```
2. `POST /account`, using the `bankId` returned above
```json
{"accountNumber": "100001", "accountHolderName": "Asha", "accountType": "SAVINGS", "balance": 5000, "bank": {"bankId": 1}}
```
3. Open a second account, then `POST /account/transfer`
```json
{"senderAccountNumber": "100001", "receiverAccountNumber": "100002", "amount": 500}
```

The demo database is shared, so use a different IFSC, contact and account number if these already exist.

## Run Locally

**Requirements:** JDK 25 and PostgreSQL. The Maven wrapper is included.

```bash
git clone https://github.com/sauravkr3107/Bank-Management-Application.git
cd Bank-Management-Application

# create an empty PostgreSQL database first, then:
export DB_URL=jdbc:postgresql://localhost:5432/bank_management
export DB_USERNAME=your_username
export DB_PASSWORD=your_password

./mvnw spring-boot:run
```

On Windows PowerShell, set variables as `$env:DB_URL="..."` and run `.\mvnw.cmd spring-boot:run`.

Then open http://localhost:8080/swagger-ui/index.html. Set `PORT` to use a different port.

## Tests

```bash
./mvnw test
```

Includes tests for the exception handler's response format and an application context test. The context test needs the database settings above.

## Planned Improvements

- Authentication and role-based access with Spring Security
- Transaction history and account statements
- Exact money handling with `BigDecimal` and safeguards for concurrent transfers
- Service-layer unit tests

## Author

**Saurav Kumar** · Java Developer
[GitHub](https://github.com/sauravkr3107) · [LinkedIn](https://www.linkedin.com/in/saurav-kumar-796163237) · [LeetCode](https://leetcode.com/u/sauravkumar3107/)
