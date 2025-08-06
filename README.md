# Event Reservation System – Database Schema

This document outlines the database schema for the **Event Reservation System**, including tables for users, events, categories, halls, and reservations.

---

## 📋 Tables Overview

### 1. `USER`

Stores information about the users of the system.

| Field        | Type        | Description              |
|--------------|-------------|--------------------------|
| `id`         | Integer     | Primary Key              |
| `user_name`  | String      | Name of the user         |
| `email`      | String      | User's email address     |
| `password`   | String      | Hashed password          |
| `contact`    | String      | Contact number           |
| `status`     | String/Enum | Account status           |
| `img_url`    | String      | Profile image URL        |
| `role`       | String      | User role (e.g., admin)  |
| `created_at` | Timestamp   | Account creation time    |
| `updated_at` | Timestamp   | Last updated time        |

---

### 2. `EVENT`

Represents event details available for reservation.

| Field              | Type        | Description                      |
|-------------------|-------------|----------------------------------|
| `id`              | Integer     | Primary Key                      |
| `name`            | String      | Event name                       |
| `description`     | Text        | Detailed description             |
| `category`        | String      | Event category (legacy)          |
| `per_person_price`| Decimal     | Price per attendee               |
| `img_url`         | String      | Event image URL                  |
| `hall_id`         | Integer     | Foreign Key to `HALL`            |
| `category_id`     | Integer     | Foreign Key to `CATEGORY`        |
| `created_at`      | Timestamp   | Creation time                    |
| `updated_at`      | Timestamp   | Last updated time                |
| `status`          | String/Enum | Availability or status flag      |

---

### 3. `CATEGORY`

Defines categories for events (e.g., wedding, seminar).

| Field        | Type      | Description              |
|--------------|-----------|--------------------------|
| `id`         | Integer   | Primary Key              |
| `name`       | String    | Category name            |
| `image_url`  | String    | Category image URL       |
| `created_at` | Timestamp | Creation time            |
| `updated_at` | Timestamp | Last updated time        |
| `status`     | String    | Status (active/inactive) |

---

### 4. `HALL`

Represents halls where events can be hosted.

| Field        | Type      | Description                |
|--------------|-----------|----------------------------|
| `id`         | Integer   | Primary Key                |
| `name`       | String    | Hall name                  |
| `description`| Text      | Hall description           |
| `capacity`   | Integer   | Max capacity of attendees  |
| `image_url`  | String    | Image of the hall          |
| `created_at` | Timestamp | Creation time              |
| `updated_at` | Timestamp | Last updated time          |
| `status`     | String    | Status (active/inactive)   |

---

### 5. `RESERVATION`

Tracks event reservations made by users.

| Field             | Type      | Description                     |
|-------------------|-----------|---------------------------------|
| `id`              | Integer   | Primary Key                     |
| `res_date`        | Date      | Date of reservation             |
| `res_time`        | Time      | Time of reservation             |
| `check_in_date`   | Date      | Check-in date                   |
| `check_out_date`  | Date      | Check-out date                  |
| `check_in_time`   | Time      | Check-in time                   |
| `check_out_time`  | Time      | Check-out time                  |
| `head_count`      | Integer   | Number of attendees             |
| `total_price`     | Decimal   | Total cost of the reservation   |
| `event_id`        | Integer   | Foreign Key to `EVENT`          |
| `user_id`         | Integer   | Foreign Key to `USER`           |
| `status`          | String    | Status (pending/confirmed/etc.)|
| `created_at`      | Timestamp | Reservation creation time       |
| `updated_at`      | Timestamp | Last updated time               |

---

## 🧩 Relationships Overview

- A **`USER`** can make many **`RESERVATION`s**.
- A **`RESERVATION`** is linked to one **`EVENT`** and one **`USER`**.
- An **`EVENT`** belongs to one **`CATEGORY`** and is hosted in one **`HALL`**.

---

## ✅ Notes

- `created_at` and `updated_at` fields are automatically managed timestamps.
- `status` fields can be used for soft deletes or availability tracking.
- Ensure appropriate foreign key constraints and indexing for performance.

---

