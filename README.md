# User Details Management System

A comprehensive Spring Boot application for managing user profiles with authentication and complete contact information management.

## Features

### 🔐 Authentication & Security
- User registration and login
- Secure password encryption with BCrypt
- Session-based authentication with Spring Security
- Protected routes and user authorization

### 👤 Profile Management
- Complete user profile management
- Update personal information (name, email, password)
- Secure user authentication system

### 📞 Contact Information Management
- **Multiple Phone Numbers**: Work, Home, Mobile, Other
- **Multiple Email Addresses**: Work, Personal, Other  
- **Multiple Addresses**: Home, Work, Billing, Shipping, Other
- Full CRUD operations (Create, Read, Update, Delete) for all contact types
- Custom labels for personalized organization

### 🎨 Modern User Interface
- Responsive Bootstrap 5 design
- Clean and intuitive user experience
- Mobile-friendly interface
- Professional styling with Font Awesome icons

## Technologies Used

- **Backend**: Spring Boot 3.2.0
- **Security**: Spring Security with form-based authentication
- **Database**: Spring Data JPA with H2 (development) / MySQL (production)
- **Frontend**: Thymeleaf templates with Bootstrap 5.3.0
- **Build Tool**: Maven
- **Java Version**: 17

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher
- MySQL (for production) - optional for development

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd UserDetails
   ```

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**
   - Open your browser and navigate to `http://localhost:8080`
   - The application will redirect to the login page

### Database Configuration

#### Development (H2 Database)
The application uses H2 in-memory database by default for development:
- **URL**: `jdbc:h2:mem:userdetailsdb`
- **Console**: Available at `http://localhost:8080/h2-console`
- **Username**: `sa`
- **Password**: (empty)

#### Production (MySQL)
To use MySQL for production, update `application.properties`:
```properties
# Uncomment and configure these properties
spring.datasource.url=jdbc:mysql://localhost:3306/userdetailsdb
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
```

## Usage

### Getting Started
1. **Register**: Create a new account using the registration form
2. **Login**: Sign in with your credentials
3. **Profile**: Access your profile dashboard after successful login

### Managing Contact Information

#### Phone Numbers
- Add multiple phone numbers with different types (Work, Home, Mobile, Other)
- Assign custom labels for better organization
- Delete unwanted phone numbers

#### Email Addresses  
- Manage multiple email addresses (Work, Personal, Other)
- Add custom labels for each email
- Remove email addresses as needed

#### Addresses
- Store multiple addresses (Home, Work, Billing, Shipping, Other)
- Complete address information including street, city, state, ZIP, and country
- Custom labeling for easy identification
- Full address management with edit and delete capabilities

## Project Structure

```
src/
├── main/
│   ├── java/com/userdetails/
│   │   ├── entity/          # JPA entities (User, PhoneNumber, EmailAddress, Address)
│   │   ├── repository/      # Data access layer
│   │   ├── service/         # Business logic layer
│   │   ├── controller/      # Web controllers
│   │   ├── config/          # Security and application configuration
│   │   └── UserDetailsApplication.java
│   └── resources/
│       ├── templates/       # Thymeleaf templates
│       │   ├── auth/        # Authentication pages
│       │   └── profile/     # Profile management pages
│       └── application.properties
└── test/                    # Test files
```

## API Endpoints

### Authentication
- `GET /` - Redirect to login
- `GET /login` - Login page
- `POST /login` - Process login
- `GET /register` - Registration page
- `POST /register` - Process registration
- `POST /logout` - Logout

### Profile Management
- `GET /profile` - User profile dashboard
- `POST /profile/update` - Update user information
- `POST /profile/phone/add` - Add phone number
- `POST /profile/phone/delete/{id}` - Delete phone number
- `POST /profile/email/add` - Add email address
- `POST /profile/email/delete/{id}` - Delete email address
- `POST /profile/address/add` - Add address
- `POST /profile/address/delete/{id}` - Delete address

## Security Features

- Password encryption using BCrypt
- CSRF protection (disabled for development)
- Session management
- Protected routes requiring authentication
- User input validation

## Development

### Running in Development Mode
```bash
mvn spring-boot:run
```

### Building for Production
```bash
mvn clean package
java -jar target/user-details-0.0.1-SNAPSHOT.jar
```

### Database Console (Development)
Access H2 console at: `http://localhost:8080/h2-console`

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Support

For support and questions, please create an issue in the repository.
