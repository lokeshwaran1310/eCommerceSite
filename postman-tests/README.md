# Postman Test Screenshots

## Instructions for Testing

### 1. Authentication Tests
- Test `/auth/login` with valid credentials
- Test `/auth/login` with invalid credentials
- Save JWT token for subsequent requests

### 2. User Management Tests (ADMIN only)
- GET `/api/users` - List all users
- POST `/api/users` - Create new user
- GET `/api/users/{id}` - Get user by ID
- PUT `/api/users/{id}` - Update user
- DELETE `/api/users/{id}` - Delete user

### 3. Product Management Tests
- GET `/api/products` - List all products (USER/ADMIN)
- POST `/api/products` - Create product (ADMIN only)
- GET `/api/products/{id}` - Get product by ID
- PUT `/api/products/{id}` - Update product (ADMIN only)
- DELETE `/api/products/{id}` - Delete product (ADMIN only)

### 4. Product Filtering Tests
- GET `/api/products/filter/category/Electronics`
- GET `/api/products/filter/price-range?minPrice=100&maxPrice=1000`
- GET `/api/products/filter/name/laptop`
- GET `/api/products/filter/advanced?category=Electronics&minPrice=500`

### 5. Order Management Tests
- POST `/api/orders` - Create order
- GET `/api/orders/{id}` - Get order by ID
- GET `/api/orders/user/{userId}` - Get user orders
- GET `/api/orders/user/{userId}/date-range?startDate=2024-01-01&endDate=2024-12-31`

### 6. Order Item Tests
- POST `/api/order-items` - Create order item
- GET `/api/order-items/{id}` - Get order item
- GET `/api/order-items/order/{orderId}` - Get items by order

### 7. Pagination Tests
- GET `/api/products/page?page=0&size=5&sort=name,asc`
- GET `/api/orders/page?page=0&size=10&sort=orderDate,desc`

### 8. Validation Error Tests
- POST requests with invalid data (empty fields, invalid formats)
- Test validation messages in response

### 9. Authorization Tests
- Access ADMIN endpoints with USER/MANAGER token (should fail)
- Access MANAGER endpoints with USER token (should fail)
- Access protected endpoints without token (should fail)
- Test role hierarchy: ADMIN > MANAGER > USER

## Sample Test Data

### Login Requests
```json
// Admin Login
{
  "username": "admin",
  "password": "adminpassword"
}

// Manager Login
{
  "username": "manager",
  "password": "managerpassword"
}

// User Login
{
  "username": "user",
  "password": "userpassword"
}
```

### Create User Request
```json
{
  "username": "testuser",
  "email": "test@example.com",
  "password": "password123",
  "role": "USER"
}

// Manager User
{
  "username": "testmanager",
  "email": "manager@example.com",
  "password": "password123",
  "role": "MANAGER"
}
```

### Create Product Request
```json
{
  "name": "Gaming Laptop",
  "description": "High-performance gaming laptop",
  "price": 1299.99,
  "category": "Electronics"
}
```

### Create Order Request
```json
{
  "orderDate": "2024-01-15",
  "status": "PENDING",
  "userId": 1
}
```

### Create Order Item Request
```json
{
  "quantity": 2,
  "productId": 1,
  "orderId": 1
}
```

## Expected Screenshots
1. Login success response with JWT token
2. Product creation (ADMIN role)
3. Product filtering by category
4. Product filtering by price range
5. Order creation
6. User orders retrieval
7. Pagination example
8. Validation error response
9. Authorization failure (403 Forbidden)
10. Swagger UI with JWT authorization

## Notes
- Include request headers showing Authorization: Bearer <token>
- Show both successful responses and error responses
- Demonstrate role-based access control
- Include response status codes and timing