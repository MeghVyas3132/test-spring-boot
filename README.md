# Test Spring Boot Application

A simple Spring Boot REST API with basic endpoints and JSON responses.

## Features

- REST API endpoints
- JSON responses
- Basic model and controller structure
- Health check endpoint
- Ready for deployment

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher

## Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/MeghVyas3132/test-spring-boot.git
   cd test-spring-boot
   ```

2. Build the project:
   ```bash
   mvn clean install
   ```

3. Run the application:
   ```bash
   mvn spring-boot:run
   ```

   Or run the JAR file:
   ```bash
   java -jar target/demo-0.0.1-SNAPSHOT.jar
   ```

## API Endpoints

- GET `/api/`: Basic API information
- GET `/api/items`: List of sample items
- GET `/api/health`: Health check endpoint

## Testing

Run the tests using Maven:
```bash
mvn test
```

## Deployment

This application can be easily deployed to platforms like:
- AWS Elastic Beanstalk
- Heroku
- DigitalOcean App Platform
- Azure App Service

## Building for Production

To create a production build:
```bash
mvn clean package -DskipTests
```

The JAR file will be created in the `target` directory.

## License

This project is open source and available under the [MIT License](LICENSE).