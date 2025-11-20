# Hotel Availability Search Resolver API

This project implements a **Hotel Search Resolver** service built with **Spring Boot**, following a strict **Hexagonal Architecture (Ports & Adapters)**, using:

- **Java 21** as the programming language
- **Spring Boot 3.5.7** for building the application
- **Kafka** for asynchronous communication
- **MongoDB** for persistence
- **Springdoc OpenAPI** for documentation
- **Docker Compose** for fully containerized execution  
- **Micrometer** and **Prometheus** for metrics collection
- **Grafana** for metrics visualization

The project follows best practices in software architecture, ensuring a clean separation of concerns and maintainability. 
It is designed with hexagonal architecture principles, allowing for easy adaptability and scalability.
## Swagger UI

The API documentation is available via Swagger UI at:
[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

## Running the Application

To run the application using Docker Compose, execute the following command in the project root directory:

```bash
docker-compose up --build
```

## Environment Variables

The application can be configured using the following environment variables:
- `SPRING_DATA_MONGODB_URI`: MongoDB connection URI (default: `mongodb://localhost:27017/hotel-search-resolver`)
- `KAFKA_BOOTSTRAP_SERVERS`: Kafka bootstrap servers (default: `localhost:9092`)
- `KAFKA_GROUP_ID`: Kafka consumer group ID (default: `hotel-search-resolver-group`)

## Postman Collection

A Postman collection for testing the API is available in the root directory as `Hotel_Search_Resolver_API.postman_collection.json`.

## Grafana Dashboard

You can monitor the application's metrics using Grafana. The dashboard is in the next link:
[Grafana Dashboard](http://localhost:3000/d/spring-endpoints/spring-endpoint-timings?orgId=1&from=now-5m&to=now&timezone=browser&editPanel=1)

## Endpoints

The following endpoints are available in the Hotel Availability Search Resolver API:

- **POST /search**: Creates a new search request. Accepts a JSON payload with the search details and returns the search ID.
- **GET /search/count**: Retrieves the count of searches for a specific search ID. Accepts a query parameter `searchId` and returns the count along with search details.

## Test Coverage

To analyze the test coverage of the project, you can use the built-in coverage tool in IntelliJ IDEA. Follow these steps:

1. Open the project in IntelliJ IDEA.
2. Navigate to the test class or package you want to analyze.
3. Right-click on the test class or package and select `Run 'Tests' with Coverage`.
4. Once the tests are executed, IntelliJ will display a coverage report highlighting the covered and uncovered lines of code.
5. To view a detailed report, click on the `Coverage` tab at the bottom of the IDE.

This tool provides a visual representation of the code coverage, making it easy to identify areas that need more testing.
