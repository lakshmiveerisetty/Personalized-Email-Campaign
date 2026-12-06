# Personalized Email Campaign

## Project Overview
Personalized Email Campaign is a Java Spring Boot backend application that allows users to upload recipient details through a CSV file and send personalized emails automatically.

The application validates email addresses, removes duplicate recipients, sends personalized messages, and stores campaign history in a MySQL database.

## Technologies Used
- Java 25
- Spring Boot 4.2.0
- Spring Data JPA
- MySQL
- Spring Boot Mail
- Apache Commons CSV
- REST APIs
- Swagger / OpenAPI
- Maven
- Eclipse IDE

## Features
- Upload recipient details using CSV files.
- Validate CSV headers and email addresses.
- Support different CSV column orders.
- Remove invalid and duplicate email addresses.
- Send personalized emails using recipient names.
- Track successful and failed email counts.
- Calculate campaign success rate.
- Store campaign history in MySQL.
- View campaign history.
- Search campaigns by ID.
- Update campaign names.
- Delete campaign records.
- Pagination and sorting.
- API documentation using Swagger UI.

## Future Enhancements

- Schedule email campaigns.
- Add email templates.
- Support campaign attachments.
- Implement user authentication and authorization.

## Project Architecture

```text
Client (Swagger / Postman)
          |
          v
      Controller
          |
          v
       Service
          |
          v
 Utility / Repository
          |
          v
        MySQL
```
## CSV File Format

Example:

```csv
name,email
Lakshmi,lakshmi@example.com
Rahul,rahul@example.com
```

The application also supports reversed column order.

## API Documentation

After starting the application, open:

http://localhost:8080/swagger-ui/index.html

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE personalized_email_campaign;
```

Configure database and Gmail SMTP credentials using environment variables:

- MAIL_USERNAME
- MAIL_PASSWORD
- DB_USERNAME
- DB_PASSWORD

Never commit passwords or other secrets to GitHub.

## Running the Project

1. Clone or download the repository.
2. Open the project in Eclipse or another Java IDE.
3. Configure the required environment variables.
4. Create the MySQL database.
5. Run the Spring Boot application.
6. Open Swagger UI to test the REST APIs.

## Author

Java Backend Developer
