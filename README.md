# 💼 Guage Sales and Quotation

A **Spring Boot** web application to manage products, categories, users, carts, and orders — designed for businesses to handle **sales and quotation processes** efficiently.

---

## 🚀 Features

* User, Product, Category, Cart, and Order management
* Image upload for products and users
* Category-wise product mapping
* Pagination and search functionality
* RESTful API design
* Exception handling and validation
* MySQL database integration

---

## 🧠 Tech Stack

| Layer               | Technology                                     |
| ------------------- | ---------------------------------------------- |
| **Backend**         | Java, Spring Boot, Spring Web, Spring Data JPA |
| **Database**        | MySQL                                          |
| **Build Tool**      | Maven                                          |
| **Logging**         | SLF4J / Logback                                |
| **API Testing**     | Postman                                        |
| **Version Control** | Git & GitHub                                   |

---

## 🏗️ Project Modules

1. **User Module** – Manage users
2. **Category Module** – Manage product categories
3. **Product Module** – Manage product details and link with categories
4. **Cart Module** – Manage user cart and items
5. **Order Module** – Manage order placement and history

---

## 🔗 API Endpoints

### 🧩 User APIs

| Method | Endpoint                  | Description                   |
| ------ | ------------------------- | ----------------------------- |
| POST   | `/users`                  | Create a new user             |
| GET    | `/users`                  | Get all users                 |
| GET    | `/users/{userId}`         | Get user by ID                |
| PUT    | `/users/{userId}`         | Update user                   |
| DELETE | `/users/{userId}`         | Delete user                   |
| GET    | `/users/search/{keyword}` | Search users by name or email |

---

### 🗂️ Category APIs

| Method | Endpoint                                        | Description                              |
| ------ | ----------------------------------------------- | ---------------------------------------- |
| POST   | `/categories`                                   | Create a new category                    |
| GET    | `/categories`                                   | Get all categories                       |
| GET    | `/categories/{categoryId}`                      | Get category by ID                       |
| PUT    | `/categories/{categoryId}`                      | Update category                          |
| DELETE | `/categories/{categoryId}`                      | Delete category                          |
| POST   | `/categories/{categoryId}/products`             | Create a product under specific category |
| PUT    | `/categories/{categoryId}/products/{productId}` | Update product under specific category   |
| GET    | `/categories/products/{categoryId}`             | Get all products of a specific category  |

---

### 📦 Product APIs

| Method | Endpoint                      | Description                 |
| ------ | ----------------------------- | --------------------------- |
| POST   | `/products`                   | Create a new product        |
| GET    | `/products`                   | Get all products            |
| GET    | `/products/{productId}`       | Get product by ID           |
| PUT    | `/products/{productId}`       | Update product              |
| DELETE | `/products/{productId}`       | Delete product              |
| GET    | `/products/search/{subtitle}` | Search products by subtitle |

---

### 🛒 Cart APIs

| Method | Endpoint                         | Description                  |
| ------ | -------------------------------- | ---------------------------- |
| POST   | `/carts/{userId}`                | Add item(s) to a user's cart |
| GET    | `/carts/{userId}`                | Get cart details for a user  |
| DELETE | `/carts/{userId}/items/{itemId}` | Remove item from user's cart |
| DELETE | `/carts/{userId}`                | Clear the entire cart        |

---

### 📬 Order APIs

| Method | Endpoint                | Description               |
| ------ | ----------------------- | ------------------------- |
| POST   | `/orders`               | Place a new order         |
| GET    | `/orders`               | Get all orders            |
| GET    | `/orders/{orderId}`     | Get order by ID           |
| GET    | `/orders/user/{userId}` | Get all orders for a user |
| DELETE | `/orders/{orderId}`     | Cancel or delete order    |

---

## ⚙️ Setup Instructions

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/prashantMchandanfule/guage-sales-and-quotation.git
```

### 2️⃣ Navigate to Project Directory

```bash
cd guage-sales-and-quotation
```

### 3️⃣ Configure Database

Update your **`application.properties`** file:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/electronic_store
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 4️⃣ Run the Application

```bash
mvn spring-boot:run
```

### 5️⃣ Test in Browser or Postman

```bash
http://localhost:9090/
```

---

## 🧾 Folder Structure

```
Guage Sales and Quotation/
│
├── src/
│   ├── main/
│   │   ├── java/com/lcwd/electronic/store/
│   │   │   ├── controllers/
│   │   │   ├── dtos/
│   │   │   ├── entities/
│   │   │   ├── repositories/
│   │   │   ├── services/
│   │   │   └── exceptions/
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
├── .gitignore
└── README.md
```

---

## 📧 Contact

**Author:** Prashant Chandanphule
**Email:** [pmchandanfule@gmail.com](mailto:pmchandanfule@gmail.com)
**GitHub:** [prashantMchandanfule](https://github.com/prashantMchandanfule)

---

⭐ *If you like this project, don’t forget to star the repository on GitHub!*
