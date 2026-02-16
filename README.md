# Fraud Detection Service

A Spring Boot microservice that detects fraudulent transactions by processing transaction events and publishing them to a RabbitMQ message broker for real-time fraud detection analysis.

## Overview

This service provides a REST API endpoint that accepts transaction events, validates them, and publishes them to a RabbitMQ exchange for downstream fraud detection processing.

## Features

- **REST API**: POST endpoint to submit transaction events
- **Message Publishing**: Publishes events to RabbitMQ with headers-based routing
- **Type Safety**: Strongly typed transaction types (DEPOSIT, TRANSFER, WITHDRAWAL)
- **Error Handling**: Comprehensive exception handling and error responses
- **Configuration**: Environment-based configuration for RabbitMQ connection settings

## Prerequisites

- Java 21 or higher
- Maven 3.6+
- RabbitMQ running and accessible (default: localhost:5672)

## Installation

### 1. Clone the repository
```bash
git clone https://github.com/yourusername/fraud-detection-service.git
cd fraud-detection-service
```

### 2. Build the project
```bash
mvn clean package
```

### 3. Run the service
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8081"
```

The service will start on `http://localhost:8081` by default (or the port specified in `application.yaml`).

## Configuration

### Environment Variables

- `rabbitHost` (default: `localhost`) - RabbitMQ host address
- `rabbitExchange` (default: `fraud_exchange`) - RabbitMQ exchange name
- `server.port` (default: `8080`) - HTTP server port

### Application Configuration

Edit `src/main/resources/application.yaml`:

```yaml
server:
  port: 8081

spring:
  application:
    name: fraud-detection-service
```

## API Documentation

### POST /fraud-detection/post-transaction

Submit a transaction event for fraud detection processing.

**Request Body:**
```json
{
  "event": {
    "id": "txn-12345678",
    "userId": "user-987654",
    "amount": 1500.50,
    "currency": "USD",
    "timestamp": "2026-02-15T19:35:00+02:00",
    "type": "TRANSFER"
  }
}
```

**Field Descriptions:**
- `id` (String): Unique transaction identifier
- `userId` (String): User ID associated with the transaction
- `amount` (Number): Transaction amount
- `currency` (String): Currency code (e.g., USD, EUR)
- `timestamp` (String): ISO 8601 formatted timestamp
- `type` (String): Transaction type - one of: `DEPOSIT`, `TRANSFER`, `WITHDRAWAL`

**Response:**
```json
{
  "message": "Transaction event published successfully"
}
```

**Error Response (500):**
```json
{
  "message": "Failed to publish transaction event: {error details}"
}
```

### Example Request

```bash
curl -X POST http://localhost:8081/fraud-detection/post-transaction \
  -H "Content-Type: application/json" \
  -d '{
    "event": {
      "id": "txn-12345678",
      "userId": "user-987654",
      "amount": 1500.50,
      "currency": "USD",
      "timestamp": "2026-02-15T19:35:00+02:00",
      "type": "TRANSFER"
    }
  }'
```

## Project Structure

```
fraud-detection-service/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── api/                    # REST controllers
│   │   │   ├── commands/               # Command pattern implementations
│   │   │   ├── interfaces/             # Core interfaces
│   │   │   ├── objects/                # Domain objects
│   │   │   ├── producer/               # RabbitMQ producer
│   │   │   ├── requests/               # Request DTOs
│   │   │   └── org/example/
│   │   │       └── Main.java           # Application entry point
│   │   └── resources/
│   │       └── application.yaml        # Application configuration
│   └── test/
│       └── java/                       # Unit tests
├── pom.xml                             # Maven configuration
└── README.md                           # This file
```

## Architecture

### Design Patterns Used

1. **Command Pattern**: `PublishTransactionCommand` encapsulates the publishing action
2. **Producer Pattern**: `FraudProducer` handles RabbitMQ message publishing
3. **Request/Response Pattern**: `PostTransactionEventRequest` wraps transaction data

### Technology Stack

- **Framework**: Spring Boot 3.2.1
- **Message Broker**: RabbitMQ with AMQP Client 5.21.0
- **Build Tool**: Maven
- **Language**: Java 21
- **Logging**: Logback with SLF4J
- **Serialization**: Jackson ObjectMapper

## Dependencies

Core dependencies:
- `org.springframework.boot:spring-boot-starter-web:3.2.1` - Spring Boot web support
- `com.rabbitmq:amqp-client:5.21.0` - RabbitMQ client
- `ch.qos.logback:logback-classic:1.4.14` - Logging implementation

## Development

### Building

```bash
mvn clean compile
```

### Running Tests

```bash
mvn test
```

### Creating a JAR

```bash
mvn clean package
```

## Troubleshooting

### RabbitMQ Connection Issues

If you get connection errors:
1. Ensure RabbitMQ is running: `rabbitmq-server`
2. Check RabbitMQ host configuration via `rabbitHost` environment variable
3. Verify default port 5672 is accessible

### Port Already in Use

If port 8081 is already in use, change it:
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8082"
```

Or edit `application.yaml`:
```yaml
server:
  port: 8082
```

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Support

For issues, questions, or suggestions, please open an issue on the GitHub repository.

