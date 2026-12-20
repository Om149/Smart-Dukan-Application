# DukaanIQ - Full Stack Retail Management System

DukaanIQ is a React + Vite frontend connected to a Java 17 / Spring Boot 3 backend and MySQL.

## Included modules
- Dashboard: revenue, sales, products, customers, low-stock count and recent sales.
- Products: create, view, edit, delete, search and category/SKU information.
- Inventory: current stock, minimum stock warnings and manual stock adjustments.
- Sales & Billing: enter a customer name or choose an existing customer; add one or more products and quantities; choose payment method and discount; calculate totals; save the sale. The backend checks available stock and deducts sold quantities in the same database transaction.
- Customers and Suppliers: create, view, edit and delete.
- Analytics: monthly revenue and top-selling products.
- Settings: store configuration persisted in MySQL.


## Application Screenshots

### Dashboard
<img width="1917" height="911" alt="Dashboard" src="https://github.com/user-attachments/assets/568f900c-9afb-481c-9838-35acca21ce96" />


### Products
<img width="1917" height="902" alt="Products" src="https://github.com/user-attachments/assets/3c303d67-ec4b-45cc-a6a6-b70083ba8254" />


### Sales
<img width="1917" height="907" alt="Sales" src="https://github.com/user-attachments/assets/93ef8d59-baac-44b6-89cd-90b004d917d2" />


### Analytics
<img width="1917" height="907" alt="Analytics" src="https://github.com/user-attachments/assets/f6c69749-09e2-4807-bdd2-f7e7c56941d1" />


## Requirements
- Java 17 or newer
- Maven 3.6+
- MySQL Server 8.x
- Node.js 18+ and npm
- VS Code (recommended)

## 1. Create the database
Start MySQL Server, then run in MySQL Workbench:

```sql
CREATE DATABASE IF NOT EXISTS dukaaniq;
```

## 2. Configure the backend database login
Open `backend/src/main/resources/application.properties`.

Defaults are:
- database: `dukaaniq`
- username: `root`
- password: blank

If your MySQL root account has a password, set it in the same file:

```properties
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

Alternatively set environment variables `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD`. Do not commit real passwords to Git.

## 3. Run Spring Boot backend
Open a terminal:

```powershell
cd backend
mvn spring-boot:run
```

Backend URLs:
- `http://localhost:8080/` - API welcome response
- `http://localhost:8080/api/health` - health check
- `http://localhost:8080/api/products` - products API
- `http://localhost:8080/api/sales` - sales API

Hibernate creates/updates tables on startup using `spring.jpa.hibernate.ddl-auto=update`.

## 4. Run React frontend
Open a second terminal:

```powershell
cd frontend
npm install
npm run dev
```

Open the Vite URL, normally `http://localhost:5173`.

## 5. Record a sale (important)
1. Add at least one product in Products and set its selling price and stock quantity.
2. Open Sales & Billing.
3. Enter a customer name, or select an existing customer. The customer name can be a walk-in customer and does not have to be registered first.
4. Select a product and enter quantity. Use **Add another product** to add multiple products to one invoice.
5. Choose payment method, optionally enter discount, then click **Complete sale**.
6. The backend saves the sale and sale items in MySQL and deducts each sold quantity from product stock. If stock is insufficient, the sale is rejected and the inventory is not partially changed.

Sales request shape:

```json
{
  "customerName": "Rahul Sharma",
  "paymentMethod": "Cash",
  "discount": 0,
  "items": [
    { "productId": 1, "quantity": 2 }
  ]
}
```

The frontend sends this request to `POST http://localhost:8080/api/sales`.

## Useful MySQL checks

```sql
USE dukaaniq;
SHOW TABLES;
SELECT * FROM products;
SELECT * FROM customers;
SELECT * FROM sales ORDER BY created_at DESC;
SELECT * FROM sale_items;
SELECT id, name, stock_quantity FROM products;
```

Actual column naming can be shown by `DESCRIBE products;` because Hibernate's naming strategy maps Java camelCase fields to snake_case columns.

## API overview
- `GET/POST /api/products`
- `GET/PUT/DELETE /api/products/{id}`
- `GET/POST /api/customers`
- `GET/PUT/DELETE /api/customers/{id}`
- `GET/POST /api/suppliers`
- `GET/PUT/DELETE /api/suppliers/{id}`
- `GET /api/inventory`, `GET /api/inventory/low-stock`, `GET /api/inventory/movements`
- `PATCH /api/inventory/{productId}/adjust` with `{ "quantity": 5, "note": "Purchase" }`
- `GET/POST /api/sales`, `GET /api/sales/{id}`
- `GET /api/dashboard/summary`
- `GET /api/analytics/overview`, `/monthly-sales`, `/top-products`
- `GET/PUT /api/settings`

## Notes
- Data is stored in MySQL, not browser localStorage.
- This is a local development starter. It does not include login/authentication, role permissions, GST/tax invoices, payment gateway integration, or cloud deployment.
- Back up the MySQL database before making schema or data changes.
