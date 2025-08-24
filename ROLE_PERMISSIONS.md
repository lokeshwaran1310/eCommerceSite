# Role-Based Access Control (RBAC)

## Role Hierarchy
```
ADMIN (Highest Authority)
  ├── Full system access
  ├── User management
  ├── All product operations
  └── All order operations

MANAGER (Middle Management)
  ├── Product management (CRUD)
  ├── Order management (View/Update)
  └── Cannot manage users

USER (End Customer)
  ├── Browse products
  ├── Place orders
  └── View own orders only
```

## Detailed Permissions

### ADMIN Role
- **User Management**: ✅ Create, Read, Update, Delete users
- **Product Management**: ✅ Create, Read, Update, Delete products
- **Order Management**: ✅ View all orders, Update, Delete orders
- **Order Items**: ✅ Full access
- **System Access**: ✅ All endpoints

### MANAGER Role
- **User Management**: ❌ No access
- **Product Management**: ✅ Create, Read, Update, Delete products
- **Order Management**: ✅ View all orders, Update orders (no delete)
- **Order Items**: ✅ Full access
- **System Access**: ✅ Product and order related endpoints

### USER Role
- **User Management**: ❌ No access
- **Product Management**: ✅ Read only (browse, filter, search)
- **Order Management**: ✅ Create orders, View own orders only
- **Order Items**: ✅ Create, View own order items
- **System Access**: ✅ Customer-facing endpoints only

## API Endpoint Permissions

### Authentication Endpoints
- `POST /auth/login` - 🌐 Public
- `POST /auth/validate` - 🌐 Public

### User Management (`/api/users/**`)
- All operations - 🔴 ADMIN only

### Product Management (`/api/products/**`)
- `GET` operations - 🟢 ADMIN, MANAGER, USER
- `POST, PUT, DELETE` - 🟡 ADMIN, MANAGER only

### Product Filtering (`/api/products/filter/**`)
- All operations - 🟢 ADMIN, MANAGER, USER

### Order Management (`/api/orders/**`)
- `GET, POST` - 🟢 ADMIN, MANAGER, USER
- `PUT` - 🟡 ADMIN, MANAGER only
- `DELETE` - 🔴 ADMIN only

### Order Items (`/api/order-items/**`)
- All operations - 🟢 ADMIN, MANAGER, USER

## Security Implementation

### Spring Security Configuration
```java
// User Management - Admin only
.requestMatchers("/api/users/**").hasRole("ADMIN")

// Product CRUD - Admin and Manager
.requestMatchers(HttpMethod.POST, "/api/products/**").hasAnyRole("ADMIN", "MANAGER")
.requestMatchers(HttpMethod.PUT, "/api/products/**").hasAnyRole("ADMIN", "MANAGER")
.requestMatchers(HttpMethod.DELETE, "/api/products/**").hasAnyRole("ADMIN", "MANAGER")

// Product Viewing - All authenticated users
.requestMatchers(HttpMethod.GET, "/api/products/**").hasAnyRole("ADMIN", "MANAGER", "USER")
```

## Default Test Users

| Username | Password | Role | Purpose |
|----------|----------|------|---------|
| admin | adminpassword | ADMIN | System administration |
| manager | managerpassword | MANAGER | Product/Order management |
| user | userpassword | USER | Customer operations |

## Testing Role-Based Access

### Test Scenarios
1. **Admin Access**: Should access all endpoints
2. **Manager Access**: Should access products and orders, but not users
3. **User Access**: Should only browse products and manage own orders
4. **Cross-Role Testing**: Lower roles should get 403 Forbidden for higher role endpoints

### Expected HTTP Status Codes
- ✅ **200/201**: Authorized access
- ❌ **401**: Unauthorized (no token)
- ❌ **403**: Forbidden (insufficient role)