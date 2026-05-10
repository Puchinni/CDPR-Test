# Online Store Backend API - CD PROJEKT RED Task

This is a RESTful API for a digital game store catalogue. It allows visitors to browse and search for games, also providing administrative endpoints

## Tech Stack

- **Java 21**
- **Spring Boot 4.0.6**
- **PostgreSQL 15**
- **Docker & Docker Compose**
- **JUnit 5 & Mockito**
- **Lombok**
- **Maven**

## How to run

### Prerequisites

* Docker and Docker Desktop installed
* JDK 21

### Running the Application

1.  **Clone the repository**:
    ```bash
    git clone https://github.com/Puchinni/CDPR-Test.git
    cd CDPR-Test
    ```

2.  **Start the Database**:
    In the root directory run:
    ```bash
    docker compose up -d
    ```

3.  **Run the App**:
    Start the application in your IDE:

    The API will be available at `http://localhost:8080`

    For the first start of application default data will be initialized from DataInitializer.java

### Running Tests

To execute unit tests go to `CDPR-Test\src\test\java\org\example\cdprojectred\service` and run `GameServiceTest`

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/games` | Retrieve all games in the catalogue |
| GET | `/api/games?title={title}` | Search games by title (case-insensitive) |
| POST | `/api/games` | Add a new game to the store |
| PUT | `/api/games/{id}` | Update an existing game by ID |
| DELETE | `/api/games/{id}` | Remove a game from the store by ID |

Use file `api-requests.http` for convenient test