# Campus Lost and Found Exchange

A full-stack web application for managing lost and found items on a college campus. Students can report lost or found items, search listings, upload item images, submit ownership claims, and track claim activity. Admin users can manage users, items, and categories through a simple admin panel.

## Project Overview

Campus Lost and Found Exchange is designed to solve a common campus problem: students often lose belongings, but there is no centralized way to report, search, and recover them. This project provides one platform where students can post lost/found items, filter listings, submit claims, and communicate item recovery status.

The application uses a React frontend, a Spring Boot REST API, JWT-based authentication, and a MySQL database.

## Features

### Student Features

- Student registration and login
- JWT-based protected routes
- Student dashboard with simple statistics
- Report lost items
- Report found items
- Upload item images
- Search and filter items
- View item details
- Edit and delete own items
- Submit claims for items
- View submitted claims
- View received claims for owned items
- Approve or reject claims
- Profile management
- Bookmarks
- Activity view

### Admin Features

- Admin dashboard
- View total users, items, lost items, found items, claims, and returned items
- Manage users
- Search users
- Delete users
- Manage items
- Search items
- Delete inappropriate items
- Manage categories
- Add, edit, and delete categories

## Technology Stack

### Frontend

- React
- Vite
- React Router
- Axios
- Tailwind CSS

### Backend

- Java 21
- Spring Boot 3
- Spring Web
- Spring Security
- Spring Data JPA
- Bean Validation
- JWT
- Lombok

### Database

- MySQL

## Database Design Summary

The database is designed around users, items, claims, and supporting activity tables.

Main tables:

- `users`: Stores student and admin accounts.
- `categories`: Stores item categories such as electronics, books, ID cards, etc.
- `items`: Stores lost and found item posts.
- `item_images`: Stores image URLs linked to items.
- `claims`: Stores ownership claims submitted by users.
- `conversations`: Stores conversation records for item-related messages.
- `messages`: Stores messages between users.
- `bookmarks`: Stores saved items for users.
- `notifications`: Stores user notifications.
- `reports`: Stores reports for inappropriate items.
- `activity_logs`: Stores user activity history.

Important relationships:

- One user can post many items.
- One item belongs to one category.
- One item can have many images.
- One item can have many claims.
- One user can submit many claims.
- One user can bookmark many items.

## Folder Structure

```text
CampusLostAndFound/
├── backend/
│   ├── src/main/java/com/harsh/campuslostfound/
│   │   ├── config/
│   │   ├── controller/
│   │   ├── dto/
│   │   ├── entity/
│   │   ├── exception/
│   │   ├── mapper/
│   │   ├── repository/
│   │   ├── security/
│   │   ├── service/
│   │   └── util/
│   ├── src/main/resources/
│   └── pom.xml
├── frontend/
│   ├── src/
│   │   ├── assets/
│   │   ├── components/
│   │   ├── context/
│   │   ├── hooks/
│   │   ├── layouts/
│   │   ├── pages/
│   │   ├── services/
│   │   └── utils/
│   ├── package.json
│   └── vite.config.js
├── database/
│   ├── schema.sql
│   └── sample-data.sql
└── README.md
```

## Installation Steps

### Prerequisites

- Java 21 or newer
- Maven or Maven Wrapper
- Node.js and npm
- MySQL Server

### 1. Clone the Project

```bash
git clone <repository-url>
cd CampusLostAndFound
```

### 2. Set Up the Database

Create and initialize the MySQL database:

```bash
mysql -u root -p < database/schema.sql
mysql -u root -p < database/sample-data.sql
```

The backend is also configured with Hibernate `ddl-auto=update`, so missing tables can be created automatically during development.

### 3. Install Frontend Dependencies

```bash
cd frontend
npm install
```

## Environment Variables

The backend reads these environment variables:

```text
DB_URL=jdbc:mysql://localhost:3306/campus_lost_found?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
DB_USERNAME=root
DB_PASSWORD=root
JWT_SECRET=change-this-secret-in-production
CORS_ALLOWED_ORIGINS=http://localhost:5173
```

Default values are provided in `backend/src/main/resources/application.properties` for local development.

The frontend can use:

```text
VITE_API_URL=http://localhost:8080/api
```

If `VITE_API_URL` is not set, the frontend defaults to:

```text
http://localhost:8080/api
```

## Running Backend

From the backend folder:

```bash
cd backend
./mvnw spring-boot:run
```

On Windows:

```bash
cd backend
mvnw.cmd spring-boot:run
```

Backend runs on:

```text
http://localhost:8080
```

Base API URL:

```text
http://localhost:8080/api
```

## Running Frontend

From the frontend folder:

```bash
cd frontend
npm run dev
```

Frontend runs on:

```text
http://localhost:5173
```

## API Summary

### Authentication

- `POST /api/auth/register`
- `POST /api/auth/login`

### Users

- `GET /api/users/me`
- `PUT /api/users/me`

### Items

- `GET /api/items`
- `GET /api/items/{id}`
- `POST /api/items`
- `PUT /api/items/{id}`
- `DELETE /api/items/{id}`
- `GET /api/items/{id}/matches`

### Claims

- `POST /api/claims`
- `GET /api/claims`
- `GET /api/claims/my`
- `GET /api/claims/received`
- `PUT /api/claims/{id}?status=APPROVED`
- `PUT /api/claims/{id}?status=REJECTED`

### Categories

- `GET /api/categories`
- `POST /api/categories`
- `PUT /api/categories/{id}`
- `DELETE /api/categories/{id}`

### Dashboard

- `GET /api/dashboard/student`
- `GET /api/dashboard/admin`

### Admin

- `GET /api/admin/users`
- `DELETE /api/admin/users/{id}`
- `DELETE /api/admin/items/{id}`
- `GET /api/admin/reports`
- `PUT /api/admin/reports/{id}`
- `GET /api/admin/activity`

### Other

- `POST /api/uploads`
- `GET /api/activity`
- `GET /api/notifications`
- `POST /api/reports`

## Screenshots

Add screenshots here after running the application.

### Home Page

```text
Screenshot placeholder
```

### Student Dashboard

```text
Screenshot placeholder
```

### Item Details

```text
Screenshot placeholder
```

### Claim Management

```text
Screenshot placeholder
```

### Admin Panel

```text
Screenshot placeholder
```

## Future Improvements

- Add email notifications for claim updates.
- Add stronger image validation and file size checks.
- Add better pagination controls for large item lists.
- Add item status history.
- Add password reset flow.
- Add automated tests for backend services and frontend pages.
- Add deployment configuration for production hosting.

## License

This project is for educational and internship portfolio purposes.  
You may update this section with a specific license such as MIT if required.
