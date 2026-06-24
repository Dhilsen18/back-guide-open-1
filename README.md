# Caterpillar Mining Platform

RESTful API backend for Caterpillar Mining operations, focused on managing **Mining Equipment Units** within the mining bounded context.

## Author

**Dilsen** — update this section with your full name before submission.

## Technologies

- Java 21+ (assignment specifies Java 25 — update `java.version` in `pom.xml` when JDK 25 is installed)
- Spring Boot 3.5.8
- Spring Data JPA
- **MySQL required** (database/schema: `caterpillar`)
- OpenAPI / Swagger UI
- Domain-Driven Design layered architecture

## Bounded Contexts

This practice uses **two bounded contexts**, not just one:

| Context | Purpose |
|---------|---------|
| **`shared`** | Reusable cross-cutting elements: `GeoCoordinate`, `Result`, naming strategy, encryption, global exception handler |
| **`mining`** | Mining domain: `MiningEquipmentUnit` aggregate, endpoint `/api/v1/equipment-units`, business rules |

You only implement features for `mining` in this assignment, but `shared` is a separate bounded context as required by the rubric.

## Package layout (important)

Correct root package: `com.caterpillar.platform.u202319440`

In the IDE you may see two folders under `platform`:
- `pc27349u202319440` — **wrong/empty** (old scaffold, removed)
- `u202319440` — **correct** (contains `shared`, `mining`, and the main application class)

## Project Structure

```
com.caterpillar.platform.u202319440
├── shared/          # Shared bounded context
└── mining/          # Mining bounded context
    ├── domain/
    ├── application/
    ├── infrastructure/
    └── interfaces/
```

## Prerequisites

1. **JDK 21 or 25** installed (currently configured for JDK 21 in `pom.xml`)
2. **MySQL 8** installed and **running** on `localhost:3306` — **not optional for grading**
3. **Maven** (or use the included `mvnw` wrapper)

## Database Setup

MySQL must be running before starting the app. The app will create the `caterpillar` database automatically if it does not exist.

**Start MySQL on Windows** (run PowerShell or CMD **as Administrator**):

```powershell
net start MySQL80
```

Or open `services.msc` → find **MySQL80** → Start.

Update credentials in `src/main/resources/application.properties` if your MySQL user/password differ:

```properties
spring.datasource.username=root
spring.datasource.password=root
```

## Running the Application

```bash
cd pc27349u202319440
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

The API listens on **http://localhost:8080**.

## API Documentation

Swagger UI: **http://localhost:8080/swagger-ui.html**

## Endpoint

### POST `/api/v1/equipment-units`

Creates a new mining equipment unit.

**Request body example:**

```json
{
  "model": "CAT 797F",
  "serialNumber": "SN-12345",
  "operationStatus": "ACTIVE",
  "assignedMineSite": "Yanacocha Mine",
  "gpsLatitude": -6.4723,
  "gpsLongitude": -78.1529,
  "hoursOfOperation": 1250
}
```

**Success response (201 Created):**

```json
{
  "id": 1,
  "equipmentUnitId": "3fa85f64-5717-4562-b3fc-2c963f66afa6",
  "model": "CAT 797F",
  "serialNumber": "SN-12345",
  "operationStatus": "ACTIVE",
  "assignedMineSite": "Yanacocha Mine",
  "gpsLatitude": -6.4723,
  "gpsLongitude": -78.1529,
  "hoursOfOperation": 1250,
  "createdAt": "2026-06-23T12:00:00Z",
  "updatedAt": "2026-06-23T12:00:00Z"
}
```

## Manual Testing with curl

**Successful creation:**

```bash
curl -X POST http://localhost:8080/api/v1/equipment-units \
  -H "Content-Type: application/json" \
  -d "{\"model\":\"CAT 797F\",\"serialNumber\":\"SN-12345\",\"operationStatus\":\"ACTIVE\",\"assignedMineSite\":\"Yanacocha Mine\",\"gpsLatitude\":-6.4723,\"gpsLongitude\":-78.1529,\"hoursOfOperation\":1250}"
```

**Duplicate serial number (409 Conflict):** repeat the same request with the same `serialNumber` and `assignedMineSite`.

**Invalid GPS latitude (400 Bad Request):**

```bash
curl -X POST http://localhost:8080/api/v1/equipment-units \
  -H "Content-Type: application/json" \
  -d "{\"model\":\"CAT 797F\",\"serialNumber\":\"SN-99999\",\"operationStatus\":\"ACTIVE\",\"assignedMineSite\":\"Yanacocha Mine\",\"gpsLatitude\":95.0,\"gpsLongitude\":-78.1529,\"hoursOfOperation\":1250}"
```

**Invalid operation status (400 Bad Request):**

```bash
curl -X POST http://localhost:8080/api/v1/equipment-units \
  -H "Content-Type: application/json" \
  -d "{\"model\":\"CAT 797F\",\"serialNumber\":\"SN-88888\",\"operationStatus\":\"BROKEN\",\"assignedMineSite\":\"Yanacocha Mine\",\"gpsLatitude\":-6.4723,\"gpsLongitude\":-78.1529,\"hoursOfOperation\":1250}"
```

## Business Rules Implemented

- Unique `serialNumber` per `assignedMineSite`
- Valid `GeoCoordinate` ranges (latitude -90..90, longitude -180..180)
- `OperationStatus` limited to `ACTIVE`, `IN_MAINTENANCE`, `INACTIVE`
- Auto-generated `id` and `equipmentUnitId` (UUID)
- Auditable aggregate (`createdAt`, `updatedAt`)
- `serialNumber` encrypted at rest in MySQL, decrypted in API responses

## Packaging for Submission

Zip the project folder yourself as `pc27349u202319440.zip` (adjust NRC/student code if needed).
