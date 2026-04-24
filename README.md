# Smart Campus Sensor & Room Management API

**Developer:** Pasan Tharupathi Wijekoon
**Student ID:** w2120591
**Module:** 5COSC022C.2 Client-Server Architectures  

---

## 📖 Project Overview

The **Smart Campus API** is a robust RESTful web service designed to modernize university infrastructure management. Developed using the **JAX-RS** specification with the **Jersey** implementation, this API allows facilities managers to monitor physical rooms, manage IoT sensor deployments, and analyze historical telemetry data—all through a standardized web interface.

### Key Architectural Highlights

- **Resource-Driven Hierarchy:** Implements a clean and logical URI structure centered around campus entities (Rooms/Sensors).
- **API Versioning Control:** All endpoints are strictly versioned under `/api/v1` to ensure backward compatibility.
- **Concurrent In-Memory Storage:** Uses thread-safe Java collections (e.g., `ConcurrentHashMap`) to maintain state without a traditional database, satisfying coursework constraints while ensuring data integrity.
- **Structured Error Responses:** Employs custom Exception Mappers to deliver descriptive JSON error payloads, replacing default server error pages.
- **HATEOAS Integration:** Features a discovery endpoint that serves as a dynamic map for clients to navigate the API via hypermedia links.

### Primary API Endpoints

- `GET /api/v1` - Root discovery service.
- `GET /api/v1/rooms` - List all physical rooms.
- `POST /api/v1/rooms` - Create a new room (Prevents duplicates with `409 Conflict`).
- `DELETE /api/v1/rooms/{id}` - Remove a room (Blocked if active sensors exist).
- `GET /api/v1/sensors` - Query sensors (Supports filtering via `?type=`).
- `POST /api/v1/sensors` - Provision a new sensor (Validates room existence with `422`).
- `POST /api/v1/sensors/{id}/readings` - Submit telemetry (Blocked if sensor is in `MAINTENANCE` with `403`).

---

## 🛠 Tech Stack

- **Language:** Java 8
- **Framework:** JAX-RS (Jersey)
- **Servlet Container:** Apache Tomcat 9.0
- **Build System:** Maven
- **Data Interchange:** JSON (Jackson)

---

## 🚀 Build & Deployment Instructions

1. **Environment:** Ensure **JDK 1.8** and **Tomcat 9.0** are configured in **Apache NetBeans**.
2. **Compilation:** Right-click the project and select **Clean and Build** to generate the target artifacts.
3. **Execution:** Select **Run** to deploy the `.war` file to the local Tomcat server.
4. **Testing:** Access the discovery endpoint at `http://localhost:8080/SmartCampusAPI/api/v1`.

---

## 📝 Conceptual Report: In-depth Analysis (Appendix A)

### Section 1: Setup & Discovery Principles

**1. Analyze the JAX-RS Resource lifecycle and its implications for data synchronization.**
In JAX-RS, resource classes are **request-scoped** by default. This means the server creates a fresh instance of the class for every incoming HTTP request and destroys it once the response is sent. Since instance variables are wiped between requests, I implemented a static data store to persist information. However, because multiple users can hit these resources simultaneously, I used **Concurrent Collections** (like `ConcurrentHashMap`). This prevents "Race Conditions"—where two threads try to modify the same list at once—ensuring our in-memory "database" remains consistent and leak-proof.

**2. Evaluate the significance of HATEOAS in modern API design.**
HATEOAS (Hypermedia as the Engine of Application State) is the highest level of REST maturity. It provides clients with navigational links directly in the response. This makes the API "self-documenting." Instead of hard-coding every URL, a client can "discover" where to go next by following the links provided. This decoupling allows the server-side paths to evolve without breaking the client application.

### Section 2: Resource Management Logic

**3. Discuss the trade-offs between returning Resource IDs vs. Full Objects.**
Returning only **IDs** is highly bandwidth-efficient, making it ideal for mobile clients on slow networks. However, it forces the client to make extra "round-trip" requests to get details. Returning **Full Objects** (as done in this project) is more developer-friendly; it provides all necessary data in a single request, reducing latency and simplifying the client-side logic, which is suitable for the scale of a campus management system.

**4. Justify the idempotency of the DELETE operation.**
An operation is idempotent if repeating it multiple times has no additional effect on the server's state. In my implementation, the first DELETE request removes the room. Any subsequent identical request returns a `404 Not Found`. While the *response code* changes, the *state of the server* (the room being gone) remains the same. Therefore, the operation is perfectly idempotent.

### Section 3: Protocol Strictness & Collections

**5. Explain the technical outcome of a Media Type mismatch (e.g., XML sent to a JSON endpoint).**
By using `@Consumes(MediaType.APPLICATION_JSON)`, I set a strict contract. If a client attempts to send `application/xml` or `text/plain`, the JAX-RS runtime performs automatic content negotiation and rejects the request immediately. It returns an **HTTP 415 Unsupported Media Type** error, protecting the resource methods from receiving data they cannot parse.

**6. Compare Query Parameters and Path Parameters for filtering collections.**
Path parameters identify a **specific resource** (e.g., `/rooms/101`), whereas Query parameters are used to **sort or filter** a collection (e.g., `/sensors?type=CO2`). Using query parameters is superior for searching because it doesn't clutter the URI structure and allows for multiple combined filters (like `?type=CO2&status=ACTIVE`) without creating hundreds of specific endpoints.

### Section 4: Maintenance & Error Handling

**7. Describe the architectural benefits of Sub-Resource Locators.**
Sub-resource locators allow for a modular "routing" design. Instead of one massive class handling everything, a parent resource (like `Room`) can delegate work to a sub-resource (like `Sensor`). This separation of concerns makes the code significantly easier to maintain, test, and scale, as each class only handles its specific domain logic.

**8. Why is HTTP 422 semantically superior to 404 for payload reference issues?**
A **404 Not Found** usually means the URL is wrong. However, if a user posts a sensor to a valid URL but references a `roomId` that doesn't exist, the request is "processable" but "logically invalid." **422 Unprocessable Entity** explicitly tells the client: "Your JSON syntax is fine, but the data inside (the reference) is logically wrong".

**9. Assess the cybersecurity risks of exposing Java Stack Traces.**
Stack traces are a major security vulnerability as they reveal internal class names, package structures, and the exact line of code where a failure occurred. An attacker can use this "blueprint" to identify library versions and craft targeted exploits. My API uses Exception Mappers to catch all errors and return sanitized JSON messages, keeping the internal architecture hidden.

**10. Why use JAX-RS Filters for cross-cutting concerns like logging?**
Logging is a "cross-cutting concern" because it applies to every part of the API. Manually adding log statements to every method leads to "code bloat" and human error. A **JAX-RS Filter** acts as a central gatekeeper; it logs every incoming request and outgoing response automatically, ensuring 100% consistency with minimal code repetition.

---

## ✅ Final Demonstration Checklist
- [x] Discovery Endpoint with HATEOAS links.
- [x] Room POST (Conflict check) & DELETE (Linked sensors check).
- [x] Sensor POST (Room existence check - 422).
- [x] Sensor Filtering by `type`.
- [x] MAINTENANCE mode blocking readings (403 Forbidden).
- [x] Global 500 error mapping with zero stack trace exposure.

---

## 🔗 Public GitHub Repository
[https://github.com/pasantharupathi/SmartCampusAPI.git](https://github.com/pasantharupathi/SmartCampusAPI.git)
