# Task Manager (Full Stack)

A full-stack Task Management application with secure authentication, role-based access control, and a modern Angular UI.

---

## Features

- JWT Authentication (Login/Register)
- Role-based Access (Admin / User)
- Admin Dashboard (manage users & tasks)
- Task Management (Create, Edit, Delete)
- Due Dates & Categories
- Clean and responsive UI

---

## Tech Stack

**Frontend**
- Angular
- TypeScript
- HTML/CSS

**Backend**
- Spring Boot
- Spring Security
- JWT Authentication

**Database**
- MySQL / PostgreSQL

---

## How to Run

### Backend

```bash
cd backend
mvn spring-boot:run
```
### Frontend

```bash
cd frontend
npm install
ng serve
```

### API Highlights

- POST /api/auth/register
- POST /api/auth/login
- GET /api/user/profile
- GET /api/admin/users
- GET /api/tasks
- PUT /api/tasks/{id}
- DELETE /api/tasks/{id}

### Key Learnings

- Implemented JWT-based authentication
- Built role-based authorization system
- Designed REST APIs using Spring Boot
- Integrated Angular frontend with backend APIs
- Managed state and HTTP requests in Angular
