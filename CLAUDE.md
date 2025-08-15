# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a Spring Boot 3.5.4 application for fleet/vehicle management written in Java 21. The application manages vehicles, users, service records, documents, and notifications for organizations. It uses PostgreSQL as the database and includes Spring Security for authentication.

## Common Development Commands

### Build and Run
```bash
# Build the project
./mvnw clean compile

# Run tests
./mvnw test

# Run the application
./mvnw spring-boot:run

# Package the application
./mvnw clean package
```

### Database Management
```bash
# Run Flyway migrations
./mvnw flyway:migrate

# Check migration status
./mvnw flyway:info
```

## Architecture and Structure

### Core Technologies
- **Spring Boot 3.5.4** with Java 21
- **Spring Data JPA** for data persistence
- **Spring Security** for authentication/authorization
- **PostgreSQL** as the primary database
- **Lombok** for reducing boilerplate code
- **MapStruct** for object mapping
- **Spring AI** integration (Anthropic Claude and OpenAI)
- **Flyway** for database migrations

### Entity Model
The core domain revolves around multi-tenant organization structure:
- `Vehicle` - Fleet vehicles with VIN, registration, make/model, odometer readings, and JSON tags
- `User` - Organization users with roles and status
- `VehicleUser` - Many-to-many relationship between vehicles and users
- `ServiceRecord` - Vehicle maintenance and service history
- `Document` - File attachments and documentation
- `Attachment` - File storage references
- `Notification` - System notifications

### Database Configuration
- Database: `fleet_manager` on localhost:5432
- Username: `postgres` 
- Password: `1q2w3e`
- JPA shows SQL queries in development
- Hibernate DDL auto-update enabled

### Package Structure
All classes are under `org.example.carsmanagament` with entities in the `entity` subpackage.

## Development Notes

- All entities use UUID primary keys
- Multi-tenant architecture with `org_id` fields
- Timestamps (`created_at`, `updated_at`) are automatically managed
- JSON data types are supported for flexible metadata storage
- Lombok annotations reduce boilerplate (use `@Getter`, `@Setter`)
- The project includes Spring AI dependencies for potential AI integration