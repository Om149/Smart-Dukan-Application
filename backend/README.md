# DukaanIQ Backend

Spring Boot 3 + Java 17 + MySQL REST API for the DukaanIQ frontend.

## 1. Requirements
- JDK 17+
- MySQL Server 8+
- Maven (or open this folder in IntelliJ/VS Code with Java support)

## 2. Database configuration
Edit `src/main/resources/application.properties` and replace `YOUR_MYSQL_PASSWORD` with your MySQL root password. The database `dukaaniq` is created automatically by the JDBC URL if the MySQL user has permission.

## 3. Run
From this folder:

```powershell
mvn spring-boot:run
```

The API starts at `http://localhost:8080`.

## 4. API endpoints

| Module | Method | Endpoint |
|---|---|---|
| Products | GET | `/api/products` |
| Products | GET | `/api/products?search=rice` |
| Products | GET | `/api/products/{id}` |
| Products | POST | `/api/products` |
| Products | PUT | `/api/products/{id}` |
| Products | DELETE | `/api/products/{id}` |
| Inventory | GET | `/api/inventory` |
| Inventory | GET | `/api/inventory/low-stock` |
| Inventory | GET | `/api/inventory/movements` |
| Inventory | PATCH | `/api/inventory/{productId}/adjust` |
| Sales | GET | `/api/sales` |
| Sales | GET | `/api/sales/{id}` |
| Sales | POST | `/api/sales` |
| Customers | GET/POST | `/api/customers` |
| Customers | GET/PUT/DELETE | `/api/customers/{id}` |
| Suppliers | GET/POST | `/api/suppliers` |
| Suppliers | GET/PUT/DELETE | `/api/suppliers/{id}` |
| Analytics | GET | `/api/analytics/overview` |
| Analytics | GET | `/api/analytics/monthly-sales` |
| Analytics | GET | `/api/analytics/top-products` |
| Dashboard | GET | `/api/dashboard/summary` |
| Settings | GET/PUT | `/api/settings` |

### Create product JSON
```json
{
  "name": "Rice 5kg",
  "sku": "RICE-5KG",
  "category": "Groceries",
  "description": "Premium rice",
  "price": 450.00,
  "costPrice": 390.00,
  "stockQuantity": 20,
  "minStockQuantity": 5,
  "unit": "bag",
  "active": true
}
```

### Create sale JSON
Sale creation is transactional: it checks stock, creates the invoice and sale items, decreases product stock and records stock movements. If any item has insufficient stock, the whole sale is rejected.
```json
{
  "customerId": null,
  "customerName": "Walk-in Customer",
  "paymentMethod": "Cash",
  "discount": 10,
  "items": [
    { "productId": 1, "quantity": 2 }
  ]
}
```

### Adjust inventory JSON
`PATCH /api/inventory/1/adjust`
```json
{ "quantity": 5, "note": "New stock received" }
```
Use a negative quantity to record stock leaving the store.

## Important notes
- This is a starter backend, not a production-secured deployment. Authentication, user roles, audit controls, backups and stricter validation should be added before real business use.
- Product stock is stored on the Product record; Inventory is an API view over products plus stock movement history.
- The frontend currently uses local sample state in its pages. It must be updated to call these endpoints through `src/services/api.js` before the UI will save data in MySQL.
- `spring.jpa.hibernate.ddl-auto=update` creates/updates tables automatically for development. Use database migrations for production.
