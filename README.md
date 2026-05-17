# VirtualWaitress – QR-Based Restaurant Ordering System

VirtualWaitress is a full-stack QR-based restaurant ordering system developed using Spring Boot, React, and MySQL. Customers can scan a QR code assigned to a restaurant table, view the digital menu, add items to cart, and place orders directly from their devices. Restaurant staff can monitor and update order statuses through an admin dashboard.

---

## Features

### Customer Features
- QR-based table routing
- Digital menu access
- Add-to-cart functionality
- Place restaurant orders
- Table-specific ordering workflow

### Admin Features
- View all restaurant orders
- Monitor concurrent orders
- Update order status
- Order lifecycle management
  - Pending
  - Preparing
  - Completed

---

## Tech Stack

### Backend
- Java
- Spring Boot
- Spring Data JPA
- Hibernate ORM
- MySQL

### Frontend
- React
- Vite
- Axios
- React Router DOM

---

## Project Structure

```bash
VirtualWaitress
│
├── backend
│   ├── src
│   ├── pom.xml
│   └── ...
│
├── frontend
│   ├── src
│   ├── package.json
│   └── ...
│
└── README.md
```

---

## Backend Architecture

```text
Controller Layer
       ↓
Service Layer
       ↓
Repository Layer
       ↓
MySQL Database
```

---

## Database Design

### Tables

- restaurant_tables
- menu_items
- orders
- order_items

### Relationships

- One restaurant table → Many orders
- One order → Many order items
- One menu item → Many order items

---

## API Endpoints

### Menu APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | /menu | Get all menu items |
| GET | /menu/{id} | Get menu item by ID |
| POST | /menu | Add menu item |
| PUT | /menu/{id} | Update menu item |
| DELETE | /menu/{id} | Delete menu item |

---

### Table APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | /tables | Get all tables |
| GET | /tables/{id} | Get table by ID |
| POST | /tables | Add table |
| PUT | /tables/{id} | Update table |
| DELETE | /tables/{id} | Delete table |
| GET | /tables/{tableId}/menu | QR-based menu routing |

---

### Order APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | /orders | Place order |
| GET | /orders | Get all orders |
| GET | /orders/{id} | Get order by ID |
| PUT | /orders/{id}/status | Update order status |

---

## QR Workflow

1. Each restaurant table has a unique QR code.
2. QR code contains a table-specific URL.
3. Customer scans QR code.
4. React frontend fetches menu using table ID.
5. Customer adds items to cart and places order.
6. Order is stored in MySQL database.
7. Admin dashboard monitors and updates order statuses.

---

## Frontend Routes

| Route | Description |
|---|---|
| /table/:tableId/menu | Customer menu page |
| /admin/orders | Admin dashboard |

---

## Frontend Setup

```bash
cd frontend
npm install
npm run dev
```

Frontend runs on:

```text
http://localhost:5173
```

---

## Backend Setup

### Configure MySQL

Create database:

```sql
CREATE DATABASE virtualwaitress;
```

Update:

```text
backend/src/main/resources/application.properties
```

with your MySQL username and password.

---

### Run Backend

Open backend project in Eclipse IDE and run:

```text
VirtualwaitressApplication.java
```

Backend runs on:

```text
http://localhost:8080
```

---

## Sample QR Route

```text
http://localhost:5173/table/1/menu
```

---

## Dashboard Workflow

```text
PENDING
   ↓
PREPARING
   ↓
COMPLETED
```

Orders are automatically sorted by priority:
1. Pending
2. Preparing
3. Completed

---

## Future Enhancements

- Authentication and authorization
- Payment gateway integration
- Real-time order tracking
- Analytics dashboard
- Responsive UI improvements
- QR image generation

---

## Author

Shubham Savani