# Todo Application

A full-stack Todo application with an Angular frontend and Spring Boot backend API.

The app is meant as a playground for QA activities and/or for live coding interview (Selenium and/or RestAssured).
Application uses in-memory database to store state.

## Live coding interview preparation

1. Checkout the repository
2. Ideally, it should be possible to open the IDE, specify java runtime (21+), 
build the project (see [INTEGRATION.md](INTEGRATION.md)), and run the tests (`gradlew test`). 
Rest assured tests are located inside controller package in test, and selenium (+set of predefined PageObject classes)
in frontend package
3. It is possible, however, if one prefers to use their own test environment, to run the code in docker (see docs), or as a simple java app
and use it instead
4. Ideally, candidate should be able to run the application and example tests prior to the interview.

## Frontend and Backend Integration

This application now includes an integrated Angular frontend served directly from the Spring Boot application. For details on the integration and build process, see [INTEGRATION.md](INTEGRATION.md).

## Docker

### Building the Docker Image

To build the Docker image (including both frontend and backend), run the following command from the project root:

```bash
docker build -t todo-app .
```

### Running the Application in Docker

To run the application in a Docker container:

```bash
docker run -p 8080:8080 todo-app
```

The application will be accessible at http://localhost:8080

The Docker image now includes both the Angular frontend and Spring Boot backend. The frontend is served at the root URL, and the API endpoints are available at `/api/*`.

## API Endpoints

### Todo Lists

#### Get All Todo Lists
```
GET /api/lists
```

#### Get Todo List by ID
```
GET /api/lists/{id}
```

#### Create Todo List
```
POST /api/lists
```
Request body:
```json
{
  "name": "My Todo List"
}
```

#### Update Todo List
```
PUT /api/lists/{id}
```
Request body:
```json
{
  "name": "Updated Todo List Name"
}
```

#### Delete Todo List
```
DELETE /api/lists/{id}
```

### Todo Items

#### Get All Todo Items
```
GET /api/items
```

#### Get Todo Items by List ID
```
GET /api/lists/{listId}/items
```

#### Get Todo Item by ID
```
GET /api/items/{id}
```

#### Create Todo Item
```
POST /api/lists/{listId}/items
```
Request body:
```json
{
  "title": "Task Title",
  "description": "Task Description"
}
```

#### Update Todo Item
```
PUT /api/items/{id}
```
Request body:
```json
{
  "title": "Updated Task Title",
  "description": "Updated Task Description",
  "completed": true
}
```

#### Mark Todo Item as Completed
```
PATCH /api/items/{id}/complete
```

#### Delete Todo Item
```
DELETE /api/items/{id}
```

## API Documentation

The API is documented using Swagger/OpenAPI. You can access the Swagger UI at:
```
http://localhost:8080/swagger-ui/index.html
```

The OpenAPI specification is available at:
```
http://localhost:8080/v3/api-docs
```

## Database

The application uses an H2 in-memory database. You can access the H2 console at:
```
http://localhost:8080/h2-console
```

Connection details:
- JDBC URL: `jdbc:h2:mem:tododb`
- Username: `sa`
- Password: `password`