# Jigu Parewa — Java Spring Boot Website

A starter full-stack website for pigeon keepers, built with Java 17, Spring Boot, Thymeleaf, Spring Security, Spring Data JPA and MySQL.

## Included and working
- Responsive public landing page and navigation
- Registration with BCrypt password hashing
- Login/logout using Spring Security
- Authenticated personal loft
- Add and remove pigeons; records persist in MySQL
- Public Community, Marketplace, Races, Blog and Contact landing pages

The five public content sections are currently polished foundation pages, not full publishing, marketplace, chat or race-management systems yet.

## Requirements
- JDK 17 or newer
- MySQL 8+
- Maven 3.6+ (or import `pom.xml` in IntelliJ IDEA / VS Code)

## Database
Create a database (optional because the JDBC URL can create it):
```sql
CREATE DATABASE jigu_parewa;
```
Default local connection: `localhost:3306`, username `root`, blank password.
Override credentials before running:
- Windows PowerShell: `$env:DB_USERNAME="root"; $env:DB_PASSWORD="your_password";`
- Optional URL: `$env:DB_URL="jdbc:mysql://localhost:3306/jigu_parewa?createDatabaseIfNotExist=true"`

## Run
From this folder:
```powershell
mvn spring-boot:run
```
Open http://localhost:8080

If Maven is not installed, install a JDK and Maven or open the project in IntelliJ IDEA and run `JiguParewaApplication.java`. The `mvnw` wrapper is not included in this starter archive.

## First use
1. Open `/register` and create an account.
2. Log in at `/login`.
3. Open `/loft` and add your pigeons.
4. Data is stored in MySQL.

## Main structure
- `src/main/java/com/jiguparewa/model` — JPA entities
- `repository` — database repositories
- `service` — authentication lookup
- `config` — Spring Security
- `controller` — routes and form handling
- `src/main/resources/templates` — Thymeleaf pages
- `src/main/resources/static/css` — responsive styles

## Next development modules
Community posts/comments, marketplace listings and seller workflow, race/event registration and results, blog CMS, contact form/email, profile editing, image upload, pagination and automated tests.
