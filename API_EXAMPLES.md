# API Testing Examples for WMS Demo

## Products API

### Get All Products
```http
GET http://localhost:8080/api/products
```

### Get Product by ID
```http
GET http://localhost:8080/api/products/1
```

### Get Product by SKU
```http
GET http://localhost:8080/api/products/sku/LAPTOP-001
```

### Search Products
```http
GET http://localhost:8080/api/products/search?keyword=laptop
```

### Get Products by Category
```http
GET http://localhost:8080/api/products/category/Electronics
```

### Get All Categories
```http
GET http://localhost:8080/api/products/categories
```

### Create New Product
```http
POST http://localhost:8080/api/products
Content-Type: application/json

{
  "sku": "TABLET-001",
  "name": "Business Tablet",
  "description": "10-inch tablet for business use",
  "category": "Electronics",
  "price": 599.99,
  "unit": "piece",
  "reorderLevel": 15,
  "reorderQuantity": 50
}
```

### Update Product
```http
PUT http://localhost:8080/api/products/1
Content-Type: application/json

{
  "sku": "LAPTOP-001",
  "name": "Premium Business Laptop",
  "description": "High-performance laptop with extended warranty",
  "category": "Electronics",
  "price": 1399.99,
  "unit": "piece",
  "reorderLevel": 12,
  "reorderQuantity": 60
}
```

### Delete Product
```http
DELETE http://localhost:8080/api/products/1
```

---

## Warehouses API

### Get All Warehouses
```http
GET http://localhost:8080/api/warehouses
```

### Get Warehouse by ID
```http
GET http://localhost:8080/api/warehouses/1
```

### Get Active Warehouses
```http
GET http://localhost:8080/api/warehouses/active
```

### Create New Warehouse
```http
POST http://localhost:8080/api/warehouses
Content-Type: application/json

{
  "code": "WH-004",
  "name": "East Coast Distribution",
  "address": "100 Harbor Street",
  "city": "Boston",
  "state": "MA",
  "zipCode": "02101",
  "country": "USA",
  "phone": "+1-555-0104",
  "email": "eastcoast@warehouse.com",
  "capacity": 7000,
  "status": "ACTIVE"
}
```

### Update Warehouse
```http
PUT http://localhost:8080/api/warehouses/1
Content-Type: application/json

{
  "code": "WH-001",
  "name": "Central Warehouse - Expanded",
  "address": "123 Main Street",
  "city": "New York",
  "state": "NY",
  "zipCode": "10001",
  "country": "USA",
  "phone": "+1-555-0101",
  "email": "central@warehouse.com",
  "capacity": 15000,
  "status": "ACTIVE"
}
```

---

## Inventory API

### Get All Inventory
```http
GET http://localhost:8080/api/inventory
```

### Get Inventory by Product
```http
GET http://localhost:8080/api/inventory/product/1
```

### Get Inventory by Warehouse
```http
GET http://localhost:8080/api/inventory/warehouse/1
```

### Get Specific Inventory Item
```http
GET http://localhost:8080/api/inventory/product/1/warehouse/1
```

### Get Low Stock Items
```http
GET http://localhost:8080/api/inventory/low-stock?threshold=50
```

### Get Total Quantity for Product
```http
GET http://localhost:8080/api/inventory/product/1/total
```

### Create Inventory Item
```http
POST http://localhost:8080/api/inventory
Content-Type: application/json

{
  "productId": 1,
  "warehouseId": 3,
  "quantity": 25
}
```

### Add Stock to Existing Inventory
```http
POST http://localhost:8080/api/inventory/add-stock
Content-Type: application/json

{
  "productId": 1,
  "warehouseId": 1,
  "quantity": 50
}
```

### Remove Stock
```http
POST http://localhost:8080/api/inventory/remove-stock
Content-Type: application/json

{
  "productId": 1,
  "warehouseId": 1,
  "quantity": 10
}
```

### Reserve Stock
```http
POST http://localhost:8080/api/inventory/reserve
Content-Type: application/json

{
  "productId": 1,
  "warehouseId": 1,
  "quantity": 5
}
```

### Release Reserved Stock
```http
POST http://localhost:8080/api/inventory/release
Content-Type: application/json

{
  "productId": 1,
  "warehouseId": 1,
  "quantity": 5
}
```

---

## Orders API

### Get All Orders
```http
GET http://localhost:8080/api/orders
```

### Get Order by ID
```http
GET http://localhost:8080/api/orders/1
```

### Get Orders by Status
```http
GET http://localhost:8080/api/orders/status/PENDING
```

### Get Orders by Type
```http
GET http://localhost:8080/api/orders/type/OUTBOUND
```

### Get Orders by Warehouse
```http
GET http://localhost:8080/api/orders/warehouse/1
```

### Create New Order
```http
POST http://localhost:8080/api/orders
Content-Type: application/json

{
  "warehouseId": 1,
  "orderType": "OUTBOUND",
  "customerName": "Alice Johnson",
  "customerEmail": "alice.johnson@example.com",
  "shippingAddress": "789 Client Street, New York, NY 10002",
  "notes": "Urgent delivery required"
}
```

### Add Item to Order
```http
POST http://localhost:8080/api/orders/1/items
Content-Type: application/json

{
  "productId": 4,
  "quantity": 3
}
```

### Update Order Status
```http
PUT http://localhost:8080/api/orders/1/status
Content-Type: application/json

{
  "status": "PROCESSING"
}
```

Status values: PENDING, PROCESSING, COMPLETED, CANCELLED

### Complete Order Workflow Example

#### 1. Create Order
```http
POST http://localhost:8080/api/orders
Content-Type: application/json

{
  "warehouseId": 1,
  "orderType": "OUTBOUND",
  "customerName": "Demo Customer",
  "customerEmail": "demo@example.com",
  "shippingAddress": "Demo Address"
}
```

#### 2. Add Items (repeat for each item)
```http
POST http://localhost:8080/api/orders/{orderId}/items
Content-Type: application/json

{
  "productId": 5,
  "quantity": 10
}
```

#### 3. Start Processing (reserves inventory)
```http
PUT http://localhost:8080/api/orders/{orderId}/status
Content-Type: application/json

{
  "status": "PROCESSING"
}
```

#### 4. Complete Order (updates inventory)
```http
PUT http://localhost:8080/api/orders/{orderId}/status
Content-Type: application/json

{
  "status": "COMPLETED"
}
```

---

## Testing with cURL

### Products
```bash
# Get all products
curl http://localhost:8080/api/products

# Create product
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "sku": "HEADSET-001",
    "name": "Wireless Headset",
    "description": "Noise-canceling wireless headset",
    "category": "Electronics",
    "price": 199.99,
    "unit": "piece",
    "reorderLevel": 20,
    "reorderQuantity": 100
  }'
```

### Inventory
```bash
# Get low stock items
curl "http://localhost:8080/api/inventory/low-stock?threshold=30"

# Add stock
curl -X POST http://localhost:8080/api/inventory/add-stock \
  -H "Content-Type: application/json" \
  -d '{
    "productId": 1,
    "warehouseId": 1,
    "quantity": 25
  }'
```

### Orders
```bash
# Create order
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "warehouseId": 1,
    "orderType": "OUTBOUND",
    "customerName": "Test Customer",
    "customerEmail": "test@example.com"
  }'

# Update order status
curl -X PUT http://localhost:8080/api/orders/1/status \
  -H "Content-Type: application/json" \
  -d '{"status": "PROCESSING"}'
```

---

## Testing with PowerShell

### Get Request
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/products" -Method GET
```

### Post Request
```powershell
$body = @{
    sku = "TEST-001"
    name = "Test Product"
    category = "Test"
    price = 99.99
    unit = "piece"
    reorderLevel = 10
    reorderQuantity = 50
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/products" -Method POST -Body $body -ContentType "application/json"
```

---

## Using REST Client Extension (VS Code)

If you have the REST Client extension installed in VS Code, you can use this file directly:
1. Install "REST Client" extension
2. Click "Send Request" above any HTTP request
3. View response in a new tab

---

## Quick Test Scenarios

### Scenario 1: Stock Management
1. Check current inventory: GET /api/inventory
2. Add stock: POST /api/inventory/add-stock
3. Verify update: GET /api/inventory/product/{id}

### Scenario 2: Order Processing
1. Create order: POST /api/orders
2. Add items: POST /api/orders/{id}/items
3. Process: PUT /api/orders/{id}/status (PROCESSING)
4. Check inventory reserved: GET /api/inventory
5. Complete: PUT /api/orders/{id}/status (COMPLETED)
6. Verify inventory updated: GET /api/inventory

### Scenario 3: Product Search
1. Get categories: GET /api/products/categories
2. Search by category: GET /api/products/category/Electronics
3. Search by keyword: GET /api/products/search?keyword=laptop
4. Get product details: GET /api/products/1
