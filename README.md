# 🌍 Smart Tourist Management System — Backend

<div align="center">

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring%20Security-JWT-6DB33F?style=for-the-badge&logo=spring-security&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.9-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)

A full-featured **REST API** for managing tourist destinations, tour packages, bookings, guides, and reviews — built with Spring Boot 3.2, Spring Security + JWT, and MySQL.

[Features](#-features) • [Tech Stack](#-tech-stack) • [Getting Started](#-getting-started) • [API Docs](#-api-endpoints) • [Project Structure](#-project-structure)

</div>

---

## ✨ Features

- 🔐 **JWT Authentication** — Stateless auth with BCrypt password hashing
- 👥 **Role-Based Access Control** — TOURIST, ADMIN, GUIDE roles
- 🗺️ **Destination Management** — CRUD with categories, ratings, reviews
- 📦 **Tour Package Booking** — Full booking lifecycle with guide selection
- 🧭 **Guide Management** — Availability tracking, language, experience
- ⭐ **Review System** — Star ratings with automatic average calculation
- 📊 **Admin Dashboard** — Revenue stats, booking management
- 🛡️ **Global Exception Handling** — Consistent error responses
- 📄 **Pagination & Filtering** — For destinations and packages

---

## 🛠️ Tech Stack

| Technology | Version | Purpose |
|---|---|---|
| Java | 17 | Programming Language |
| Spring Boot | 3.2.0 | Application Framework |
| Spring Security | 6.x | Authentication & Authorization |
| Spring Data JPA | 3.2.0 | Database ORM Layer |
| Hibernate | 6.x | JPA Implementation |
| MySQL | 8.0 | Relational Database |
| JWT (jjwt) | 0.12.6 | Token-based Authentication |
| Lombok | Latest | Boilerplate Code Reduction |
| Maven | 3.9 | Build & Dependency Management |

---

## 📋 Prerequisites

Make sure the following are installed before running this project:

- ✅ **Java 17** — [Download from Adoptium](https://adoptium.net/)
- ✅ **Maven 3.9+** — [Download Maven](https://maven.apache.org/download.cgi)
- ✅ **MySQL 8.0+** — [Download MySQL](https://dev.mysql.com/downloads/)
- ✅ **IntelliJ IDEA** (recommended) or any Java IDE

---

## 🚀 Getting Started

### Step 1 — Clone the Repository

```bash
git clone https://github.com/yourusername/smart-tourist-system.git
cd smart-tourist-system/backend
```

### Step 2 — Create MySQL Database

Open MySQL Workbench or MySQL CLI and run:

```sql
CREATE DATABASE IF NOT EXISTS smart_tourist_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
```

### Step 3 — Configure Application Properties

Open `src/main/resources/application.properties` and update:

```properties
# ── Database ──────────────────────────────────────────────────
spring.datasource.url=jdbc:mysql://localhost:3306/smart_tourist_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD_HERE   ← Change this
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# ── Hibernate / JPA ───────────────────────────────────────────
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
spring.jpa.generate-ddl=true

# ── Server ────────────────────────────────────────────────────
server.port=8080

# ── JWT ───────────────────────────────────────────────────────
app.jwt.secret=SmartTouristSecretKey2024VeryLongSecretKeyForJWTTokenGeneration
app.jwt.expiration=86400000

# ── CORS ──────────────────────────────────────────────────────
app.cors.allowed-origins=http://localhost:3000
```

### Step 4 — Install Dependencies & Run

```bash
# Using Maven
mvn clean install
mvn spring-boot:run
```

Or in **IntelliJ IDEA**:
- Open the project folder
- Wait for Maven to download dependencies
- Right-click `SmartTouristApplication.java` → **Run**

### Step 5 — Seed Sample Data

Once the server starts, tables are auto-created by Hibernate. Run this SQL in MySQL Workbench to add sample data:

```sql
USE smart_tourist_db;

-- Admin User (password: password)
INSERT INTO users (name, email, password, role, enabled, created_at, updated_at)
VALUES (
  'Admin User', 'admin@smarttour.com',
  '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi',
  'ADMIN', 1, NOW(), NOW()
);

-- Sample Destinations
INSERT INTO destinations (name, description, location, category, country, state,
  average_rating, total_reviews, active, best_time_to_visit, entry_fee, image_url, created_at, updated_at)
VALUES
('Taj Mahal', 'UNESCO World Heritage Site — ivory-white marble mausoleum.', 'Agra', 'HERITAGE', 'India', 'Uttar Pradesh', 4.8, 0, 1, 'October to March', 'INR 50', 'https://images.unsplash.com/photo-1564507592333-c60657eea523?w=800', NOW(), NOW()),
('Bali Beaches', 'Tropical paradise with stunning beaches and rice terraces.', 'Bali', 'BEACH', 'Indonesia', 'Bali', 4.9, 0, 1, 'April to October', 'Free', 'https://images.unsplash.com/photo-1537996194471-e657df975ab4?w=800', NOW(), NOW()),
('Swiss Alps', 'World-class skiing and breathtaking mountain scenery.', 'Interlaken', 'MOUNTAIN', 'Switzerland', 'Bern', 4.9, 0, 1, 'Dec-Mar for skiing', 'Varies', 'https://images.unsplash.com/photo-1531366936337-7c912a4589a7?w=800', NOW(), NOW()),
('Kyoto Temples', 'Ancient capital with 1600+ Buddhist temples.', 'Kyoto', 'CULTURAL', 'Japan', 'Kyoto', 4.8, 0, 1, 'March to May', 'Varies', 'https://images.unsplash.com/photo-1545569341-9eb8b30979d9?w=800', NOW(), NOW()),
('Serengeti Safari', 'Witness the Great Migration in natural habitat.', 'Serengeti', 'WILDLIFE', 'Tanzania', 'Mara', 4.9, 0, 1, 'June to October', '$60/day', 'https://images.unsplash.com/photo-1516426122078-c23e76319801?w=800', NOW(), NOW()),
('Amazon Rainforest', 'Worlds largest rainforest with incredible biodiversity.', 'Manaus', 'NATURE', 'Brazil', 'Amazonas', 4.7, 0, 1, 'June to November', 'From $50', 'https://images.unsplash.com/photo-1518182170546-07661fd94144?w=800', NOW(), NOW());

-- Sample Guides
INSERT INTO guides (name, email, phone, bio, languages, experience_years, average_rating, available, active, created_at, updated_at)
VALUES
('Rajesh Kumar', 'rajesh@guide.com', '+91-9876543210', 'Heritage specialist with 10 years at UNESCO sites.', 'Hindi, English', 10, 4.8, 1, 1, NOW(), NOW()),
('Maria Santos', 'maria@guide.com', '+62-81234567890', 'Bali born expert in temples, cuisine and beaches.', 'Indonesian, English, Spanish', 7, 4.9, 1, 1, NOW(), NOW()),
('Hans Mueller', 'hans@guide.com', '+41-791234567', 'Certified alpine guide with 15 years of trekking.', 'German, English, French', 15, 4.7, 1, 1, NOW(), NOW()),
('Yuki Tanaka', 'yuki@guide.com', '+81-9012345678', 'Kyoto cultural expert — temples, tea ceremonies.', 'Japanese, English', 8, 4.9, 1, 1, NOW(), NOW());

-- Sample Tour Packages
INSERT INTO tour_packages (title, description, price, duration_days, max_capacity, available_slots, includes, excludes, difficulty_level, active, destination_id, created_at, updated_at)
VALUES
('Taj Mahal Heritage Tour', '3-day Mughal Empire journey. Visit Taj Mahal at sunrise.', 4999, 3, 20, 15, 'Hotel, Breakfast, Guide, Transport', 'Flights, Dinner', 'EASY', 1, 1, NOW(), NOW()),
('Bali Paradise Explorer', '7-day all-inclusive Bali experience.', 29999, 7, 15, 10, 'Resort, All meals, Guide, Airport transfer', 'International flights', 'EASY', 1, 2, NOW(), NOW()),
('Swiss Alps Adventure Trek', '5-day alpine trekking with chalet stays.', 79999, 5, 10, 8, 'Chalet, All meals, Equipment, Guide', 'International flights', 'CHALLENGING', 1, 3, NOW(), NOW()),
('Kyoto Cultural Immersion', '5 days exploring temples and tea ceremonies.', 39999, 5, 12, 8, 'Traditional inn, Breakfast, Tea ceremony, Guide', 'International flights', 'EASY', 1, 4, NOW(), NOW()),
('Serengeti Wildlife Safari', '6-day luxury safari with daily game drives.', 149999, 6, 8, 4, 'Luxury lodge, All meals, Game drives, Guide', 'International flights, Visa', 'MODERATE', 1, 5, NOW(), NOW());
```

### Step 6 — Verify Server is Running

Open your browser and visit:
```
http://localhost:8080/api/destinations
```
You should see JSON data with destinations. ✅

---

## 📁 Project Structure

```
src/main/java/com/tourist/
│
├── SmartTouristApplication.java          ← Main entry point
│
├── config/
│   ├── SecurityConfig.java               ← Spring Security + CORS config
│   └── JpaConfig.java                    ← JPA/Hibernate configuration
│
├── controller/
│   ├── AuthController.java               ← POST /api/auth/login, /register
│   ├── DestinationController.java        ← GET/POST/PUT/DELETE /api/destinations
│   ├── PackageController.java            ← GET/POST/PUT/DELETE /api/packages
│   ├── BookingController.java            ← GET/POST/PUT /api/bookings
│   ├── GuideController.java              ← GET/POST/PUT/DELETE /api/guides
│   ├── ReviewController.java             ← GET/POST /api/reviews
│   └── AdminController.java              ← GET /api/admin/dashboard
│
├── service/
│   ├── AuthService.java                  ← Login, Register logic
│   ├── DestinationService.java           ← Destination CRUD + search
│   ├── PackageService.java               ← Package management
│   ├── BookingService.java               ← Booking creation + cancellation
│   ├── GuideService.java                 ← Guide availability management
│   └── ReviewService.java                ← Review + rating calculation
│
├── repository/
│   ├── UserRepository.java
│   ├── DestinationRepository.java
│   ├── TourPackageRepository.java
│   ├── BookingRepository.java
│   ├── GuideRepository.java
│   └── ReviewRepository.java
│
├── entity/
│   ├── User.java                         ← users table | Role: TOURIST, ADMIN, GUIDE
│   ├── Destination.java                  ← destinations table
│   ├── TourPackage.java                  ← tour_packages table
│   ├── Booking.java                      ← bookings table
│   ├── Guide.java                        ← guides table
│   └── Review.java                       ← reviews table
│
├── dto/
│   ├── AuthDTO.java                      ← LoginRequest, RegisterRequest, AuthResponse
│   ├── DestinationDTO.java
│   ├── PackageDTO.java
│   ├── BookingDTO.java
│   ├── GuideDTO.java
│   └── ReviewDTO.java
│
├── security/
│   ├── JwtTokenProvider.java             ← Generate & validate JWT tokens
│   ├── JwtAuthenticationFilter.java      ← Intercept requests, set SecurityContext
│   └── UserDetailsServiceImpl.java       ← Load user from DB for Spring Security
│
└── exception/
    ├── GlobalExceptionHandler.java       ← Handles all exceptions, returns JSON errors
    ├── ResourceNotFoundException.java    ← 404 errors
    └── BadRequestException.java          ← 400 errors

src/main/resources/
└── application.properties               ← DB config, JWT secret, server port
```

---

## 🔌 API Endpoints

### 🔐 Authentication
| Method | Endpoint | Access | Description |
|---|---|---|---|
| `POST` | `/api/auth/register` | Public | Create new tourist account |
| `POST` | `/api/auth/login` | Public | Login and receive JWT token |

### 🗺️ Destinations
| Method | Endpoint | Access | Description |
|---|---|---|---|
| `GET` | `/api/destinations` | Public | Get all destinations (paginated, searchable) |
| `GET` | `/api/destinations/featured` | Public | Get featured destinations for home page |
| `GET` | `/api/destinations/{id}` | Public | Get single destination by ID |
| `POST` | `/api/destinations` | Admin | Create new destination |
| `PUT` | `/api/destinations/{id}` | Admin | Update destination |
| `DELETE` | `/api/destinations/{id}` | Admin | Delete destination |

### 📦 Tour Packages
| Method | Endpoint | Access | Description |
|---|---|---|---|
| `GET` | `/api/packages` | Public | Get all packages (paginated) |
| `GET` | `/api/packages/{id}` | Public | Get single package details |
| `GET` | `/api/packages/destination/{id}` | Public | Get packages for a destination |
| `POST` | `/api/packages` | Admin | Create new package |
| `PUT` | `/api/packages/{id}` | Admin | Update package |
| `DELETE` | `/api/packages/{id}` | Admin | Delete package |

### 📅 Bookings
| Method | Endpoint | Access | Description |
|---|---|---|---|
| `POST` | `/api/bookings` | Auth | Create a new booking |
| `GET` | `/api/bookings/my` | Auth | Get current user's bookings |
| `GET` | `/api/bookings` | Admin | Get all bookings |
| `PUT` | `/api/bookings/{id}/status` | Admin | Confirm or cancel a booking |
| `PUT` | `/api/bookings/{id}/cancel` | Auth | Cancel own booking |

### 🧭 Guides
| Method | Endpoint | Access | Description |
|---|---|---|---|
| `GET` | `/api/guides` | Public | Get all guides |
| `GET` | `/api/guides/available` | Public | Get available guides only |
| `POST` | `/api/guides` | Admin | Add new guide |
| `PUT` | `/api/guides/{id}` | Admin | Update guide |
| `DELETE` | `/api/guides/{id}` | Admin | Remove guide |

### ⭐ Reviews
| Method | Endpoint | Access | Description |
|---|---|---|---|
| `POST` | `/api/reviews` | Auth | Submit a review |
| `GET` | `/api/reviews/destination/{id}` | Public | Get reviews for a destination |

### 📊 Admin
| Method | Endpoint | Access | Description |
|---|---|---|---|
| `GET` | `/api/admin/dashboard` | Admin | Get stats: users, bookings, revenue |

---

## 🔒 Authentication

This API uses **JWT Bearer Token** authentication.

**Login Request:**
```json
POST /api/auth/login
{
  "email": "admin@smarttour.com",
  "password": "password"
}
```

**Login Response:**
```json
{
  "id": 1,
  "name": "Admin User",
  "email": "admin@smarttour.com",
  "role": "ADMIN",
  "accessToken": "eyJhbGciOiJIUzI1NiJ9...",
  "tokenType": "Bearer"
}
```

**Using the token in subsequent requests:**
```
Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...
```

---

## 🗃️ Database Schema

```
users               destinations          tour_packages
─────────────       ──────────────────    ──────────────────────
id (PK)             id (PK)               id (PK)
name                name                  title
email (unique)      description           description
password (BCrypt)   location              price
role (enum)         category (enum)       duration_days
phone               country               max_capacity
enabled             state                 available_slots
created_at          average_rating        difficulty_level (enum)
updated_at          total_reviews         destination_id (FK)
                    active                created_at
                    image_url             updated_at
                    created_at
                    updated_at

bookings                        guides              reviews
────────────────────────        ──────────────       ──────────────────
id (PK)                         id (PK)              id (PK)
booking_reference               name                 user_id (FK)
user_id (FK → users)            email                destination_id (FK)
package_id (FK → packages)      phone                rating
guide_id (FK → guides)          bio                  comment
tour_date                       languages            created_at
number_of_persons               experience_years     updated_at
total_amount                    average_rating
status (enum)                   available
payment_status (enum)           active
special_requests                created_at
created_at                      updated_at
updated_at
```

---

## ⚙️ Environment Variables

| Property | Default | Description |
|---|---|---|
| `spring.datasource.url` | `jdbc:mysql://localhost:3306/smart_tourist_db` | MySQL connection URL |
| `spring.datasource.username` | `root` | MySQL username |
| `spring.datasource.password` | *(required)* | MySQL password |
| `app.jwt.secret` | Long secret string | JWT signing key |
| `app.jwt.expiration` | `86400000` | Token expiry in ms (24 hours) |
| `server.port` | `8080` | Server port |
| `app.cors.allowed-origins` | `http://localhost:3000` | Frontend URL for CORS |

---

## 🧪 Testing the API

You can test the API using:

**Browser** (GET requests only):
```
http://localhost:8080/api/destinations
http://localhost:8080/api/packages
http://localhost:8080/api/guides
```

**Postman:**
1. Import a new request
2. Set method and URL
3. For protected routes: Headers → `Authorization: Bearer <your-token>`

**cURL (Windows):**
```bash
curl -X POST http://localhost:8080/api/auth/login ^
  -H "Content-Type: application/json" ^
  -d "{\"email\":\"admin@smarttour.com\",\"password\":\"password\"}"
```

---

## 🐛 Troubleshooting

| Problem | Solution |
|---|---|
| `Access denied for user 'root'` | Update password in `application.properties` |
| Tables not created | Check `spring.jpa.hibernate.ddl-auto=update` is set |
| `Port 8080 already in use` | Change `server.port` to `8081` in properties |
| `Bad credentials` on login | Re-run seed SQL to insert admin user |
| JWT errors | Ensure `app.jwt.secret` is at least 32 characters |
| CORS errors from frontend | Verify `app.cors.allowed-origins=http://localhost:3000` |
| Java version error | Ensure Java 17 is set in IntelliJ Project Structure |

---

## 👨‍💻 Default Credentials

| Role | Email | Password |
|---|---|---|
| Admin | admin@smarttour.com | password |

> ⚠️ Change credentials before deploying to production!

---

## 📄 License

This project is for educational purposes.

---

<div align="center">
Built with ❤️ using Spring Boot 3.2 + MySQL + JWT
</div>
