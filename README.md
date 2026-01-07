# Event Booking API

A comprehensive REST API for managing event bookings built with Spring Boot and H2 database. This application provides a complete solution for event management, ticket booking, and real-time availability tracking.

## How to Run

### Prerequisites
- Java 25
- Maven (or use the included Maven wrapper)

### Running the Application

1. **Clone and navigate to the project:**
   ```bash
   cd event-booking-api
   ```

2. **Run using Maven wrapper:**
   ```bash
   ./mvnw spring-boot:run
   ```

3. **Or build and run the JAR:**
   ```bash
   ./mvnw clean package
   java -jar target/event-booking-api-0.0.1-SNAPSHOT.jar
   ```

The API will start on `http://localhost:8080`

### Database Console
Access the H2 database console at: `http://localhost:8080/h2-console`
- **JDBC URL:** `jdbc:h2:mem:testdb`
- **Username:** `sa`
- **Password:** (leave empty)

## API Endpoints

### Events Management

#### Get All Events
```http
GET /api/events
Accept: application/json
```

**Response:**
```json
{
  "success": true,
  "data": [
    {
      "id": 1,
      "name": "Spring Boot Workshop",
      "description": "Learn Spring Boot fundamentals",
      "date": "2024-12-15T10:00:00",
      "location": "Tech Hub",
      "totalTickets": 100,
      "availableTickets": 85,
      "price": 50.0
    }
  ]
}
```

**Status Codes:**
- `200 OK` - Successfully retrieved events
- `500 Internal Server Error` - Server error

#### Get Event by ID
```http
GET /api/events/{id}
Accept: application/json
```

**Parameters:**
- `id` (path) - Event ID (integer)

**Response:**
```json
{
  "success": true,
  "data": {
    "id": 1,
    "name": "Spring Boot Workshop",
    "description": "Learn Spring Boot fundamentals",
    "date": "2024-12-15T10:00:00",
    "location": "Tech Hub",
    "totalTickets": 100,
    "availableTickets": 85,
    "price": 50.0
  }
}
```

**Status Codes:**
- `200 OK` - Event found
- `404 Not Found` - Event not found
- `500 Internal Server Error` - Server error

### Ticket Booking

#### Book Tickets
```http
POST /api/events/{id}/book
Content-Type: application/json
Accept: application/json

{
  "quantity": 2
}
```

**Parameters:**
- `id` (path) - Event ID (integer)
- `quantity` (body) - Number of tickets to book (integer, min: 1)

**Response (Success):**
```json
{
  "success": true,
  "message": "Successfully booked 2 tickets for Spring Boot Workshop",
  "data": {
    "eventId": 1,
    "eventName": "Spring Boot Workshop",
    "ticketsBooked": 2,
    "remainingTickets": 83,
    "totalCost": 100.0
  }
}
```

**Response (Error):**
```json
{
  "success": false,
  "message": "Not enough tickets available. Only 5 tickets remaining.",
  "error": "INSUFFICIENT_TICKETS"
}
```

**Status Codes:**
- `200 OK` - Booking successful
- `400 Bad Request` - Invalid request (insufficient tickets, invalid quantity)
- `404 Not Found` - Event not found
- `500 Internal Server Error` - Server error

### Error Responses

All error responses follow this format:
```json
{
  "success": false,
  "message": "Error description",
  "error": "ERROR_CODE",
  "timestamp": "2024-12-15T10:30:00Z"
}
```

**Common Error Codes:**
- `EVENT_NOT_FOUND` - Event with specified ID doesn't exist
- `INSUFFICIENT_TICKETS` - Not enough tickets available
- `INVALID_QUANTITY` - Quantity must be positive
- `VALIDATION_ERROR` - Request validation failed

## How I Built It

### Tech Stack
- **Spring Boot 4.0.1** - Main framework
- **Spring Data JPA** - Database operations
- **H2 Database** - In-memory database for development
- **Maven** - Build tool
- **Java 25** - Programming language

### Architecture
```
src/main/java/com/maddyverse/event_booking_api/
├── EventBookingApiApplication.java  # Main application class
├── Event.java                       # Entity model
├── EventRepository.java             # Data access layer
├── EventService.java                # Business logic
└── EventController.java             # REST endpoints
```

### Key Features
- RESTful API design
- JSON response format with success/error handling
- In-memory H2 database with sample data
- Automatic database schema creation
- Built-in database console for debugging

### Development Process
1. Created Spring Boot project with web and JPA dependencies
2. Designed Event entity with JPA annotations
3. Implemented repository layer using Spring Data JPA
4. Built service layer for business logic
5. Created REST controller with proper HTTP status codes
6. Configured H2 database with sample data
7. Added proper error handling and response formatting

## Sample Data
The application loads sample events on startup from `data.sql`.

## Testing
Use tools like Postman, curl, or any HTTP client to test the endpoints:

```bash
# Get all events
curl http://localhost:8080/api/events

# Get specific event
curl http://localhost:8080/api/events/1

# Book 2 tickets for event ID 1
curl -X POST http://localhost:8080/api/events/1/book \
  -H "Content-Type: application/json" \
  -d '{"quantity": 2}'
```

## Configuration

### Application Properties
The application uses default Spring Boot configurations. Key settings:

- **Server Port:** 8080
- **Database:** H2 in-memory
- **JPA:** Hibernate with auto DDL
- **Logging:** INFO level

### Environment Variables
You can override default settings using environment variables:

```bash
export SERVER_PORT=8081
export SPRING_DATASOURCE_URL=jdbc:h2:mem:eventdb
./mvnw spring-boot:run
```

## Project Structure

```
event-booking-api/
├── src/
│   ├── main/
│   │   ├── java/com/maddyverse/event_booking_api/
│   │   │   ├── EventBookingApiApplication.java
│   │   │   ├── Event.java
│   │   │   ├── EventRepository.java
│   │   │   ├── EventService.java
│   │   │   └── EventController.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── data.sql
│   └── test/
├── target/
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Future Enhancements

- User authentication and authorization
- Payment integration
- Email notifications
- Event categories and filtering
- Booking history and management
- Real-time notifications
- Database migration to PostgreSQL/MySQL
- Docker containerization
- API rate limiting
- Comprehensive unit and integration tests

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/new-feature`)
3. Commit your changes (`git commit -am 'Add new feature'`)
4. Push to the branch (`git push origin feature/new-feature`)
5. Create a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Support

For questions or issues, please create an issue in the GitHub repository.
