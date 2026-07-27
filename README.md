# 🏙️ Smart-City Explorer API v2.0

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.3-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostGIS-16-316192?style=for-the-badge&logo=postgresql&logoColor=white)
![Elasticsearch](https://img.shields.io/badge/Elasticsearch-8.13-005571?style=for-the-badge&logo=elasticsearch&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Ready-2496ED?style=for-the-badge&logo=docker&logoColor=white)

Smart-City Explorer is a high-performance REST API designed for smart city applications, featuring advanced spatial capabilities. It provides location-based spatial queries using PostGIS and offers fast, flexible full-text search on place names using Elasticsearch.

With Version 2.0, Data Transfer Object (DTO) layers have been introduced, and OpenAPI 3 (Swagger) integration is fully complete.

---

## 🏛️ Architecture Diagram

```mermaid
graph TD
    Client([📱 Client / Web App])
    API[⚙️ Spring Boot REST API v2.0]
    PostGIS[(🗺️ PostgreSQL + PostGIS)]
    Elastic[(🔍 Elasticsearch 8)]
    
    Client -- HTTP GET/POST --> API
    API -- ST_DWithin / Spatial Query --> PostGIS
    API -- Fuzzy Search / Full-Text Search --> Elastic
    API -- DTO / Entity Mapping --> API
    
    subgraph Docker Network [smart-city-explorer_default]
        API
        PostGIS
        Elastic
    end
```

---

## 🚀 Quick Start (One-Click Setup)

The PostGIS and Elasticsearch infrastructure of the project is managed via Docker Compose. Make sure Docker is installed and running on your system.

1. **Start the Infrastructure (Database & Search Engine)**
   ```bash
   docker compose up -d
   ```
   This command will download and run the PostgreSQL (PostGIS) and Elasticsearch containers in the background. (Ports: `5432` and `9200`)

2. **Run the Application**
   You can start the application locally or via Docker (If Java 21 is not installed on your machine, you can compile and run it with Docker):

   **With Local Java 21 (Recommended):**
   ```bash
   ./mvnw spring-boot:run
   ```

   **Using Docker only:**
   ```bash
   docker run --rm --name smart-city-api \
     --network smart-city-explorer_default \
     -p 8080:8080 \
     -e SPRING_DATASOURCE_URL=jdbc:postgresql://postgis:5432/smartcitydb \
     -e SPRING_ELASTICSEARCH_URIS=http://elasticsearch:9200 \
     -v "${PWD}:/app" -w /app \
     maven:3.9.6-eclipse-temurin-21 mvn spring-boot:run
   ```

3. **Sample Data (Seed Data)**
   When the application starts for the first time, 15 real-world places from Istanbul and Ankara (hospitals, cafes, subway stations, etc.) with precise coordinates are automatically seeded into PostGIS and Elasticsearch via the `DataInitializer` class.

---

## 📖 OpenAPI (Swagger) Documentation

A Swagger UI is ready for you to test all the endpoints of our API and inspect request/response DTO models. Once the application is running, open the following URL in your browser:

👉 **[http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)**

### Highlighted Endpoints:
* `POST /api/v1/places`: Adds a new place to the system. (Synchronized to PostGIS and Elasticsearch)
* `GET /api/v1/places/nearby`: Performs a spatial search (`ST_DWithin`) based on the provided latitude, longitude, and radius (in meters). Returns the distance as `distanceInMeters`.
* `GET /api/v1/places/search`: Performs a fuzzy text-based search on place names using Elasticsearch.

---

## 📦 Project Dependencies
- **Spring Boot 3.3.5**: Core framework
- **Spring Data JPA & Hibernate Spatial**: ORM and PostGIS JTS Core integration
- **Spring Data Elasticsearch**: Full-text search synchronization
- **Springdoc OpenAPI UI**: Swagger API documentation
- **Lombok**: Boilerplate code reduction
- **MapStruct / Custom Mapper**: Entity <-> DTO conversion

