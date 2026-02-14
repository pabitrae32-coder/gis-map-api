# GIS Map Portal — Location-Based Service

A full-stack **web map application** for viewing geographic data, managing places, and performing spatial operations. Built with **Spring Boot**, **PostgreSQL/PostGIS**, **React**, and **OpenLayers**.

---

## Overview

This project implements a **location-based service** with a REST API for place management and a responsive map client. It demonstrates integration of spatial databases, WMS layers, geocoding, and modern front-end mapping.

**Key capabilities:**

- Interactive web map with multiple basemaps and WMS overlays
- CRUD for places (points) with GeoJSON API
- Spatial queries: nearby places, nearest place, distance between points
- Road routing and driving distance/time (OSRM)
- Location search (geocoding) with area highlight
- GetFeatureInfo for WMS layers
- Mobile-responsive UI with sidebar and touch support

---

## Tech Stack

| Layer      | Technologies |
|-----------|---------------|
| **Backend** | Java 21, Spring Boot 3.x, Spring Data JPA, Spring Security, Liquibase, Hibernate Spatial, PostgreSQL, PostGIS |
| **Frontend** | React 18, Vite 5, OpenLayers 10 |
| **APIs**   | REST (JSON/GeoJSON), Nominatim (geocoding), OSRM (routing) |

---

## Features

### Map

- **Basemaps:** OpenStreetMap, Humanitarian OSM, Esri World Street, Esri World Imagery
- **WMS overlays:** Topography (Mundialis), OSM overlay (TileWMS, configurable opacity)
- **Tools:** Info (GetFeatureInfo), Add place, Distance (two-point + road route)
- **Location search:** Geocode place names (Nominatim), fit map to result, highlight searched area (dim overlay + outline); click map to clear highlight
- **My location:** Request geolocation on load, zoom to user; “My location” button to reset view
- **Places:** Red markers from API; click for name/type popup

### API

- **Places:** Create (POST), list all (GET), nearby (GET), nearest (GET), distance between two points (GET)
- **Spatial:** PostGIS geography for distance; Hibernate Spatial for point storage and queries
- **Security:** CORS configured; no auth (assignment scope)

See **[API.md](./API.md)** for full API documentation.

---

## Prerequisites

- **Java 21**
- **Maven 3.9+**
- **PostgreSQL 14+** with **PostGIS** extension
- **Node.js 18+** and npm

---

## Setup

### 1. Database

Create the database and enable PostGIS:

```bash
psql -U postgres -c "CREATE DATABASE gis_places;"
psql -U postgres -d gis_places -c "CREATE EXTENSION IF NOT EXISTS postgis;"
```

Optional — application user:

```bash
psql -U postgres -d gis_places -c "
  CREATE USER gis_app WITH PASSWORD 'your_password';
  GRANT ALL PRIVILEGES ON DATABASE gis_places TO gis_app;
  GRANT ALL ON SCHEMA public TO gis_app;
"
```

### 2. Backend

```bash
cd backend
# Optional: set DB credentials via env
# export DB_PASSWORD=your_password
mvn spring-boot:run
```

Defaults in `application.yml`: `jdbc:postgresql://localhost:5432/gis_places`, user `gis_app`, password from `DB_PASSWORD` or default. Liquibase creates the `place` table and indexes on first run.

API base: **http://localhost:8080**

### 3. Frontend

```bash
cd frontend
npm install
npm run dev
```

Open **http://localhost:5173**. The dev server proxies `/api` to the backend.

### 4. Production build

**Backend:**

```bash
cd backend
mvn clean package -DskipTests
# JAR: target/places-api-1.0.0-SNAPSHOT.jar
```

**Frontend:**

```bash
cd frontend
# Optional: set API base URL (e.g. same origin)
# export VITE_API_BASE=https://your-domain.com
npm run build
```

Serve the `dist/` output with your web server and point API requests to the backend.

---

## Project Structure

```
├── backend/                 # Spring Boot API
│   ├── src/main/java/com/gis/places/
│   │   ├── config/          # Security, CORS, Hibernate Spatial
│   │   ├── controller/      # PlaceController
│   │   ├── dto/
│   │   ├── entity/          # Place (JTS Point)
│   │   ├── repository/     # JPA + custom (PostGIS)
│   │   ├── service/
│   │   └── util/
│   └── src/main/resources/
│       ├── application.yml
│       └── db/changelog/    # Liquibase
├── frontend/                # React + Vite + OpenLayers
│   └── src/
│       ├── api/             # Places API client
│       ├── components/      # MapView, Sidebar, AppHeader, etc.
│       ├── constants/       # Basemaps, WMS layers
│       ├── hooks/            # useMap
│       └── utils/           # Geocoding, OSRM, GetFeatureInfo
├── API.md                   # API documentation
└── README.md
```

---

## Configuration

| Context   | Key / File | Description |
|-----------|------------|-------------|
| Backend   | `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` | Database connection (env or `application.yml`) |
| Backend   | `app.cors.allowed-origins` | CORS origins for frontend |
| Frontend  | `VITE_API_BASE` | API base URL (empty = same origin / proxy) |

---

## License

This project is for portfolio and educational use.
