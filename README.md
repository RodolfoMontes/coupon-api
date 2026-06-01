## Business Rules

- Coupon code is alphanumeric with 6 characters (special characters are removed automatically)
- Minimum discount value is 0.5
- Expiration date cannot be in the past
- Coupon can be created as already published
- Delete is a soft delete (data is never lost)
- Cannot delete an already deleted coupon

## Running locally

### Prerequisites

- Java 21
- Maven

### Steps

```bash
# 1. Clone the repository
git clone https://github.com/RodolfoMontes/coupon-api.git

# 2. Navigate to the project folder
cd coupon-api

# 3. Run the application
./mvnw spring-boot:run
```

Access Swagger at: http://localhost:8080/swagger-ui.html

## Running with Docker

### Prerequisites

- Docker
- Docker Compose

### Steps

```bash
# 1. Clone the repository
git clone https://github.com/RodolfoMontes/coupon-api.git

# 2. Navigate to the project folder
cd coupon-api

# 3. Build and run
docker-compose up --build
```

Access Swagger at: http://localhost:8080/swagger-ui.html

## Running tests

```bash
./mvnw test
```

## Test coverage

- **87% classes**
- **93% methods**
- **93% lines**

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /coupon | Create a new coupon |
| GET | /coupon/{id} | Find a coupon by ID |
| DELETE | /coupon/{id} | Delete a coupon (soft delete) |