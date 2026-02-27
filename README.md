# URL Shortener Service

A RESTful URL shortening service built using Spring Boot that generates unique short links for long URLs, supports optional expiration, and enables redirection and deletion of shortened URLs.

---

## 🚀 Features

- Generate unique short URLs
- Redirect short URLs to original URLs
- Optional expiration time for links
- Delete existing short URLs
- Collision handling using hashing strategy
- Layered architecture (Controller → Service → Repository)
- Clean REST API design

---

## 🛠️ Tech Stack

- **Spring Boot** – Backend framework
- **Spring Data JPA** – ORM for database interaction
- **H2 Database** – In-memory relational database
- **Maven** – Dependency management and build tool
- **Google Guava** – MurmurHash3 hashing algorithm
- **Apache Commons Lang** – Utility functions
- **Postman** – API testing

- ## 🔗 API Endpoints

### 1️⃣ Generate Short URL

**POST** `/generate`

Request Body:
```json
{
  "originalURL": "https://example.com",
  "expirationDate": "2026-12-31T23:59:59"
}

Response:

{
  "shortLink": "abc123"
}

Redirect to Original URL

GET /{shortURL}

Redirects to original URL if valid and not expired

Returns appropriate error if expired or not found

3️⃣ Delete Short URL

DELETE /delete/{shortURL}

Deletes existing short link mapping

🗄️ Database Design

The application uses an H2 in-memory database for development and testing.

URL Entity Fields

id

originalURL

shortLink

creationDate

expirationDate

⚙️ Short Link Generation Algorithm

Uses MurmurHash3 (Google Guava)

Handles potential collisions by appending unique identifiers (e.g., timestamp)

Ensures uniqueness of generated short links

Project Structure
src/main/java/
 ├── controller
 ├── service
 ├── repository
 ├── model
 ├── dto

Controller → Handles REST API requests

Service → Contains business logic

Repository → Database interaction using JPA

Model/DTO → Entity and data transfer objects
