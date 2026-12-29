# Real-Time Chat Application

A real-time messaging application designed to provide secure and instant communication between users using modern web technologies.

## Project Overview

The Real-Time Chat Application aims to allow users to register, log in, join chat rooms, and exchange messages instantly. It uses React for the frontend and Spring Boot for backend development, with MySQL for persistent data storage.

## Technology Stack

### Backend
- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- WebSocket (STOMP)
- REST APIs
- Maven

### Frontend
- React.js
- JavaScript
- HTML
- CSS

### Database
- MySQL
- Flyway Database Migration

### Development Tools
- Eclipse IDE
- MySQL Workbench
- Git
- GitHub
- Visual Studio Code

## Planned Features

- User Registration and Login
- Secure Authentication using JWT
- Real-Time Messaging
- Public and Private Chat Rooms
- Direct Messaging
- Message History
- Online User Presence
- Typing Indicators
- Unread Message Count
- Automatic Reconnection

## Project Structure

```text
RealTimeChatApplication/
│
├── backend/
│   ├── src/
│   ├── pom.xml
│   └── .gitignore
│
├── frontend/
│
├── screenshots/
│
├── .gitignore
└── README.md
```

## Database

Database Name: `realtimechat_db`

Initial database tables:

- users
- rooms
- room_members
- messages

Database migrations are managed using Flyway.

## Current Development Status

- Project workspace created.
- Spring Boot backend initialized.
- MySQL database configured.
- Flyway migration created.
- Initial database tables defined.
- Java package structure created.
- Git repository initialized.

Frontend development and application features are planned for upcoming development stages.

## How to Run Backend

1. Clone the repository.
2. Open the `backend` folder in Eclipse or another Java IDE.
3. Configure MySQL credentials.
4. Make sure MySQL is running.
5. Run `RealtimechatApplication.java`.

Backend server:

```text
http://localhost:8080
```

## Developer

**Nandini Mali**

## Project Type

Real-Time Web Application