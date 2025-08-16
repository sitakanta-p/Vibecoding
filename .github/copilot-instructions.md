<!-- Use this file to provide workspace-specific custom instructions to Copilot. For more details, visit https://code.visualstudio.com/docs/copilot/copilot-customization#_use-a-githubcopilotinstructionsmd-file -->

# User Details Spring Boot Application

This is a Spring Boot application for user profile management with authentication and CRUD operations for contact information.

## Project Structure
- **Entity Classes**: User, PhoneNumber, EmailAddress, Address with JPA relationships
- **Repositories**: JPA repositories for data access
- **Services**: Business logic layer for user management and contact information
- **Controllers**: Web controllers for authentication and profile management
- **Security**: Spring Security configuration with form-based authentication
- **Templates**: Thymeleaf templates for the web interface

## Key Features
- User registration and login
- Profile management (update personal information)
- Multiple phone numbers management (Work, Home, Mobile, Other)
- Multiple email addresses management (Work, Personal, Other)
- Multiple addresses management (Home, Work, Billing, Shipping, Other)
- CRUD operations for all contact information
- Responsive Bootstrap UI

## Technologies Used
- Spring Boot 3.2.0
- Spring Security
- Spring Data JPA
- Thymeleaf
- Bootstrap 5.3.0
- H2 Database (development)
- MySQL (production ready)
- Maven

## Development Guidelines
- Follow Spring Boot best practices
- Use proper validation annotations
- Implement proper error handling
- Maintain clean separation of concerns
- Use responsive design principles
- Follow REST conventions where applicable

## Database Configuration
- H2 in-memory database for development
- MySQL configuration available for production
- JPA auto-creates tables based on entities
