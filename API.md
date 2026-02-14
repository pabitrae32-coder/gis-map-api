# API Documentation — Places API

**Base URL:** As configured (e.g. `http://localhost:8080` in development).  
All spatial responses use **GeoJSON** where applicable.

---

## 1. Create Place

**POST** `/api/places`

Creates a new place with name, type, and geographic coordinates (WGS84).

### Request

| Header       | Value              |
|-------------|--------------------|
| Content-Type | application/json  |

**Body (JSON):**

| Field | Type   | Required | Description                    |
|-------|--------|----------|--------------------------------|
| name  | string | Yes      | Place name (max 255 chars)    |
| type  | string | Yes      | Place type (max 100 chars)    |
| lat   | number | Yes      | Latitude (-90 to 90)          |
| lon   | number | Yes      | Longitude (-180 to 180)       |

**Example:**

```json
{
  "name": "Central Park",
  "type": "park",
  "lat": 40.7829,
  "lon": -73.9654
}
```

### Response

- **201 Created** — Returns a GeoJSON Feature.

**Example:**

```json
{
  "type": "Feature",
  "id": 1,
  "geometry": {
    "type": "Point",
    "coordinates": [-73.9654, 40.7829]
  },
  "properties": {
    "id": 1,
    "uuid": "550e8400-e29b-41d4-a716-446655440000",
    "name": "Central Park",
    "type": "park",
    "active": true
  }
}
```

### Error responses

- **400 Bad Request** — Validation failed (e.g. missing name/type, lat/lon out of range). Body includes `code`, `message`, and optional `fieldErrors`.
- **500** — Internal error; message is safe (no stack trace).

---

## 2. Find Nearby Places

**GET** `/api/places/nearby`

Returns all active places within a given radius (meters) of a point.

### Query parameters

| Parameter  | Type   | Required | Description                          |
|------------|--------|----------|--------------------------------------|
| lat        | number | Yes      | Latitude (-90 to 90)                |
| lon        | number | Yes      | Longitude (-180 to 180)             |
| radiusKm   | number | No       | Radius in km (default from config, max 100) |

### Example

```
GET /api/places/nearby?lat=40.78&lon=-73.97&radiusKm=5
```

### Response

- **200 OK** — GeoJSON FeatureCollection.

**Example:**

```json
{
  "type": "FeatureCollection",
  "features": [
    {
      "type": "Feature",
      "id": 1,
      "geometry": { "type": "Point", "coordinates": [-73.9654, 40.7829] },
      "properties": { "id": 1, "name": "Central Park", "type": "park", "active": true }
    }
  ]
}
```

### Error responses

- **400** — Invalid lat/lon or radius (e.g. "Latitude must be between -90 and 90", "Radius must be greater than zero").
- **500** — Internal error.

---

## 3. Find Nearest Place

**GET** `/api/places/nearest`

Returns the single active place closest to the given point.

### Query parameters

| Parameter | Type   | Required | Description           |
|-----------|--------|----------|-----------------------|
| lat       | number | Yes      | Latitude (-90 to 90)  |
| lon       | number | Yes      | Longitude (-180 to 180) |

### Example

```
GET /api/places/nearest?lat=40.78&lon=-73.97
```

### Response

- **200 OK** — GeoJSON Feature (single place).
- **404 Not Found** — No place found for the given coordinates. Body includes `code`: `NO_PLACE_NEARBY`, `message`: "No place found for the given coordinates".

### Error responses

- **400** — Invalid lat/lon.
- **500** — Internal error.

---

## 4. Distance Between Two Points

**GET** `/api/places/distance`

Computes the distance (in meters/km) between two (lat, lon) pairs using PostGIS geography.

### Query parameters

| Parameter | Type   | Required | Description           |
|-----------|--------|----------|-----------------------|
| lat1      | number | Yes      | Latitude of first point  |
| lon1      | number | Yes      | Longitude of first point |
| lat2      | number | Yes      | Latitude of second point |
| lon2      | number | Yes      | Longitude of second point |

### Example

```
GET /api/places/distance?lat1=40.78&lon1=-73.97&lat2=40.75&lon2=-73.99
```

### Response

- **200 OK**

**Example:**

```json
{
  "distanceKm": 4.23,
  "distanceMeters": 4230.5
}
```

### Error responses

- **400** — Invalid coordinates.
- **500** — Internal error.

---

## Security

- All listed endpoints are permitted in Security configuration (no authentication required for this project scope).
- CORS is configured for allowed origins (e.g. `http://localhost:5173`, `http://localhost:3000`).
