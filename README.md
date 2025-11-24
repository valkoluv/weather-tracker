# Weather SPA Application

A Single Page Application (SPA) built with **Spring Boot** and **Vue.js** that displays real-time weather information and forecasts for cities worldwide. This project was developed as part of **Practical Work No. 9**.

## 📌 Features

  * **City Search:** Users can input a city name to fetch weather data.
  * **Current Weather:** Displays the current temperature, humidity, wind speed, and weather description.
  * **Weekly Forecast:** Shows the weather forecast for the upcoming days (filtering 5-day/3-hour data).
  * **Visuals:** Integrated weather icons directly from the OpenWeatherMap API.
  * **SPA Architecture:** No page reloads; utilizes Vue.js for dynamic content updates.

## 🛠️ Technology Stack

**Backend:**

  * **Java 17+**
  * **Spring Boot 3.x** (Web, DevTools, Lombok) [cite: 7]
  * **Maven** (Project Management)

**Frontend:**

  * **Vue.js 3** (via CDN for simplicity)
  * **Bootstrap 5** (for styling and responsiveness)
  * **HTML5 / CSS3**

**API:**

  * [OpenWeatherMap API](https://openweathermap.org/) 

## 🚀 Getting Started

Follow these steps to set up and run the project locally.

### Prerequisites

  * Java Development Kit (JDK) 17 or higher.
  * Maven installed (or use the `mvnw` wrapper included in the project).
  * An active API Key from [OpenWeatherMap](https://home.openweathermap.org/users/sign_up).

### Installation

1.  **Clone the repository:**

    ```bash
    git clone https://github.com/valkoluv/weather-tracker.git
    cd weather-tracker
    ```

2.  **Configure the API Key:**
    Open `src/main/resources/application.properties` and add your OpenWeatherMap API key:

    ```properties
    weather.api.key=YOUR_OPENWEATHER_API_KEY
    weather.api.url=https://api.openweathermap.org/data/2.5
    ```

3.  **Build the project:**

    ```bash
    mvn clean install
    ```

4.  **Run the application:**

    ```bash
    mvn spring-boot:run
    ```

## 🖥️ Usage

1.  Open your web browser and navigate to: `http://localhost:8080`
2.  Enter the name of a city (e.g., `Kyiv`, `London`, `New York`) in the search bar.
3.  Click the **"Дізнатись погоду"** (Get Weather) button.
4.  Switch between the **"Сьогодні"** (Today) and **"На тиждень"** (Weekly) tabs to view detailed information.

## 📂 Project Structure

```
src
├── main
│   ├── java
│   │   └── com.example.weatherapp
│   │       ├── controller  # REST Controllers
│   │       ├── service     # Logic to call OpenWeatherMap
│   │       └── WeatherAppApplication.java
│   └── resources
│       ├── static          # Frontend assets
│       │   └── index.html  # Vue.js SPA entry point
│       └── application.properties
```

-----
