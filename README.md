# Smart Campus Sensor & Room Management API

A RESTful API built using **JAX-RS (Jersey)** and an embedded **Grizzly HTTP Server** for managing university campus Rooms, Sensors, and Sensor Readings.

This coursework project was developed for the **Client-Server Architectures** module. It demonstrates REST principles, nested resources, exception mapping, structured JSON responses, and API request/response logging.

---

# API Overview

The API uses the following versioned base path:

/api/v1

It manages three main resources:

- **Rooms** – physical locations on campus
- **Sensors** – smart devices installed inside rooms
- **Sensor Readings** – historical measurements recorded by sensors

All responses are returned in **JSON** format, including errors.

---

# Technology Stack

| Component  | Technology                 |
| ---------- | -------------------------- |
| Language   | Java 11+                   |
| Framework  | JAX-RS (Jersey 2.39.1)     |
| Server     | Grizzly HTTP Server        |
| JSON       | Jackson                    |
| Build Tool | Maven                      |
| Storage    | In-memory Java Collections |

---

# How to Build and Run

## Requirements

- Java 11 or above
- Maven installed

## 1. Clone Repository

```bash
git clone https://github.com/YOUR_USERNAME/smart-campus-api.git
cd smart-campus-api
```
