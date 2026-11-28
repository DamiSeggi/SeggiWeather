# SeggiWeather

A weather application for learning API integration between a wrapper-backend and frontend.
Containerized with Docker.


## What does the project do?

This project demonstrates how to integrate an external API (OpenWeatherMap) in the backend and consume it from the frontend.

**The Flow:**

1. Frontend sends city name to backend
2. Backend fetches data from OpenWeatherMap
3. Backend sends formatted data to frontend
4. Frontend displays the weather


## Technology

**Backend:**
- Java 21 & Spring Boot 4
- OkHttpClient & Jackson
- JUnit 5 & Mockito (Tests)

**Frontend:**
- HTML / CSS
- JavaScript (Fetch API)

-> Containerized with Docker & Docker Compose
-> CI Pipeline with GitHub Actions


## Architecture

```
Frontend (Port 3000)
└── index.html
└── script.js
└── fetch request → Backend

Backend (Port 8080)
└── WeatherController
└── WeatherService
└── WeatherClient → OpenWeatherMap API
└── GlobalExceptionHandler
```


## Installation

### 1. Clone Repository

```bash
git clone https://github.com/DamiSeggi/SeggiWeather.git
cd SeggiWeather
```

### 2. Setup Environment Variables

Create `.env` file in root directory and insert:

```
WEATHER_API_KEY=YOUR_API_KEY_HERE
```

### 3. Start with Docker

```bash
docker compose up --build
```

- Backend runs on `http://localhost:8080`
- Frontend runs on `http://localhost:3000`
- Swagger UI available at `http://localhost:8080/swagger-ui/index.html`


## What I got better at / What I learned

- Building a Java Spring Boot wrapper backend
- Integrating external APIs (OpenWeatherMap)
- Using Java 21 Records for DTOs
- Handling HTTP requests with OkHttpClient
- Parsing JSON using Jackson (ObjectMapper & JsonNode)
- Structuring a backend service layer (Controller → Service)
- Unit testing with Mockito & Spring Test
- CI/CD automation with GitHub Actions
- Using JavaScript fetch API for API calls
- Containerizing applications with Docker and Docker Compose


## Preview

<img src="preview.png" width="300"/>