# Invoice Generator

A React/Vite invoice editor with a Spring Boot API, JWT authentication, user-owned invoice storage, and PDF/Excel export.

## Prerequisites

- Node.js 18+ and npm
- Java 21 and Maven 3.9+
- MySQL 8+

## Setup

1. Create a MySQL database named `invoice_generator` and a non-root application user with access to it.
2. Copy `backend/.env.example` to `backend/.env`, then set `DATABASE_URL`, `DATABASE_USERNAME`, `DATABASE_PASSWORD`, and a random `JWT_SECRET` of at least 32 bytes. The local `.env` file is ignored by Git and is loaded automatically by the backend.
3. Start the API:

```bash
cd backend
mvn spring-boot:run
```

4. Start the frontend in a second terminal:

```bash
npm install
npm run dev
```

The frontend runs on `http://localhost:5173` and the API on `http://localhost:8081` by default. Set `VITE_API_BASE_URL` when the API uses a different URL.

## Quality checks

```bash
npm run build
cd backend && mvn test
```
