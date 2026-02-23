# WMS Demo Application

A simple Warehouse Management System built with Spring Boot for demonstrating GitHub Copilot capabilities.

## Features

- **Product Management**: Create, read, update, and delete products
- **Inventory Management**: Track inventory levels across warehouses
- **Warehouse Management**: Manage multiple warehouse locations
- **Order Processing**: Create and manage warehouse orders

## Technology Stack

- Java 17
- Spring Boot 3.2.2
- Spring Data JPA
- H2 In-Memory Database
- Thymeleaf
- Lombok
- Maven

## Running the Application

### Prerequisites
- Java 17 or higher
- Maven 3.6+

### Steps to Run

1. Navigate to the project directory:
```bash
cd "d:\Dev\Sources\GitHub Copilot Exercise projects"
```

2. Build the project:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

4. Access the application:
- Web UI: http://localhost:8080
- H2 Console: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:wmsdb`
  - Username: `sa`
  - Password: `password`

## API Endpoints

### Products
- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID
- `POST /api/products` - Create new product
- `PUT /api/products/{id}` - Update product
- `DELETE /api/products/{id}` - Delete product

### Inventory
- `GET /api/inventory` - Get all inventory items
- `GET /api/inventory/{id}` - Get inventory item by ID
- `POST /api/inventory` - Create new inventory item
- `PUT /api/inventory/{id}` - Update inventory item

### Warehouses
- `GET /api/warehouses` - Get all warehouses
- `GET /api/warehouses/{id}` - Get warehouse by ID
- `POST /api/warehouses` - Create new warehouse
- `PUT /api/warehouses/{id}` - Update warehouse

### Orders
- `GET /api/orders` - Get all orders
- `GET /api/orders/{id}` - Get order by ID
- `POST /api/orders` - Create new order
- `PUT /api/orders/{id}/status` - Update order status

## 🎯 GitHub Copilot Demo Materials

This project includes comprehensive materials for demonstrating GitHub Copilot inline features!

### Demo Files

1. **`ReportService.java`** - Demo file with 12 incomplete methods perfect for live Copilot demos
   - Location: `src/main/java/com/demo/wms/service/ReportService.java`
   - Contains: Comment-to-code, pattern recognition, complex algorithms, and more

2. **`COPILOT_INLINE_DEMO_GUIDE.md`** - Complete demonstration guide
   - 10 detailed scenarios with step-by-step instructions
   - Talk tracks for each scenario
   - Pro tips and best practices
   - Q&A handling guide

3. **`DEMO_QUICK_REFERENCE.md`** - Quick reference card for demos
   - 30-second to 30-minute demo flows
   - Keyboard shortcuts
   - Opening lines and closing statements
   - Pre-demo checklist

### Quick Start Demo

**The "Miracle Moment" (30 seconds):**
1. Open `ReportService.java`
2. Go to `calculateTotalRevenue()` method
3. Place cursor after the TODO comment
4. Press Enter and watch Copilot generate complete business logic
5. Press Tab to accept - Done! 🎉

**For Full Demo Instructions**: See [COPILOT_INLINE_DEMO_GUIDE.md](COPILOT_INLINE_DEMO_GUIDE.md)

### What This Demonstrates

1. **Comment-to-Code**: Write what you want, get working code
2. **Smart Completion**: Context-aware suggestions from your codebase
3. **Multi-line Suggestions**: See 5-10 lines ahead in grey ghost text
4. **Pattern Recognition**: Spring Boot, streams, date/time APIs
5. **Complex Logic**: Multi-step algorithms and business rules
6. **Error Handling**: Exception patterns and validation
7. **Data Operations**: Collections, streams, filtering, mapping
8. **String Formatting**: Templates and text generation

---

## 🧪 GitHub Copilot Test Generation Demo

Show how Copilot accelerates test writing with comprehensive test demonstrations!

### Test Demo Files

1. **`ReportServiceTest.java`** - Test class with 13+ empty test methods
   - Location: `src/test/java/com/demo/wms/service/ReportServiceTest.java`
   - Demonstrates: Mock setup, assertions, edge cases, exception testing

2. **`COPILOT_TEST_DEMO_GUIDE.md`** - Complete test generation guide
   - 10 test scenarios with detailed instructions
   - Given-When-Then pattern demonstrations
   - Mock verification examples
   - Bulk test generation with Copilot Chat

### Quick Test Demo (1 minute)

**Generate a Complete Test in Seconds:**
1. Open `ReportServiceTest.java`
2. Navigate to `testCalculateTotalRevenue_WithCompletedOrders_ReturnsCorrectTotal()`
3. Type `// given` and press Enter - Copilot creates mock data
4. Type `// when` and press Enter - Copilot calls the method
5. Type `// then` and press Enter - Copilot adds assertions
6. Complete test ready! ✅

**For Full Test Demo Instructions**: See [COPILOT_TEST_DEMO_GUIDE.md](COPILOT_TEST_DEMO_GUIDE.md)

### What Test Demo Shows

1. **Complete Test Generation**: From method name to full implementation
2. **Mock Setup**: Proper Mockito configuration and stubbing
3. **Edge Cases**: Empty lists, null handling, boundary conditions
4. **Exception Testing**: assertThrows patterns for error scenarios
5. **Helper Methods**: Reusable test data creation
6. **Given-When-Then**: BDD-style test structure
7. **Verification**: Mock interaction verification with verify()
8. **Complex Assertions**: Multi-part assertions for maps and collections

---

## Sample Data

The application is pre-loaded with sample data on startup for demo purposes.

## License

This is a demo project for educational purposes.
