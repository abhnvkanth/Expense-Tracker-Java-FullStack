<<<<<<< HEAD
# Smart Expense Manager

A Spring Boot and Thymeleaf personal expense tracker. Users can register and log in, add expenses, review their transactions and categories, view dashboard summaries, filter analytics, and download PDF or Excel reports.

## Features currently in the source

- Email/password registration and login with BCrypt password hashing.
- Authenticated dashboard with monthly expense total, monthly transaction count, highest spending category, latest transaction, and category chart.
- Add and list expenses; category summary and profile pages.
- Date/category/amount filtered analytics, daily trend and category charts, top five categories, PDF and Excel exports.
- Per-user expense queries.

The Thymeleaf interface does not provide transaction edit/delete actions or pagination. Analytics presents daily trends; the Daily/Monthly/Yearly selector is not yet applied to aggregation. Exports currently download the signed-in user's full transaction history rather than the active report filter.

## Technology and structure

- Java 17, Spring Boot 3.5.4, Maven, Spring Security, Spring Data JPA/Hibernate, Thymeleaf, MySQL
- `Controller`: MVC routes; `Service`: application and report logic; `Repository`: JPA queries; `Model`: `User` and `Expence` entities; `resources/templates`: Thymeleaf views.

## Prerequisites

- JDK 17 (the project targets Java 17; use `java -version` to confirm).
- MySQL 8.x running locally.
- Maven Wrapper is included; its Windows launcher quotes Maven's executable path so installations under `Program Files` work correctly.

## MySQL and configuration

Create the local database (or let the configured MySQL URL create it if the account permits):

```sql
CREATE DATABASE expensetracker CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

Set credentials in the shell; the app no longer stores a password in the properties file. `ddl-auto=update` keeps existing records and applies compatible schema updates.

PowerShell:

```powershell
$env:DB_URL = 'jdbc:mysql://localhost:3306/expensetracker'
$env:DB_USERNAME = 'root'
$env:DB_PASSWORD = 'your-local-mysql-password'
```

The default URL is `jdbc:mysql://localhost:3306/expensetracker?createDatabaseIfNotExist=true`; username defaults to `root`, and password defaults to empty. Other optional settings are `SERVER_PORT` (8080) and `SHOW_SQL` (false). Do not commit credentials. A credential that was previously present in this local project's configuration should be rotated if it was used outside a private local database.

## Run

From the project root, with MySQL running and the environment configured:

```powershell
.\mvnw.cmd spring-boot:run
```

Or, with Maven installed:

```powershell
mvn spring-boot:run
```

Open [http://localhost:8080](http://localhost:8080). The root route opens registration; existing users can use `/login`. Registration requires a unique email and a password of at least eight characters.

## Test and package

```powershell
.\mvnw.cmd clean test
.\mvnw.cmd clean package
```

The current test suite contains a Spring application context smoke test. A successful context test requires a reachable configured MySQL database unless a test database configuration is supplied. In restricted/offline environments, Maven also needs its dependencies present in the configured local repository.

## Screenshots

Preview images are in `Expense Tracker Web App Preview/`.

## Deployment and known limitations

The repository has no Vercel deployment configuration. A conventional Spring Boot server with a persistent MySQL database is not a static Vercel deployment; use a Java-capable host (or a VM/container) and managed MySQL if deployment is needed. For the presentation, local execution is the configured path.

Other known gaps: no pagination or edit/delete controls in the Thymeleaf interface, no charts at monthly/yearly report granularity, and report export does not carry active filters. External CDN assets require network access in the browser.

## Expense REST API

All API routes require an authenticated session. Expense records are always scoped to the signed-in account; the API does not accept a user ID. Spring Security CSRF protection remains enabled, so send a valid `X-CSRF-TOKEN` header on POST, PUT, and DELETE requests. See [API_TESTING_GUIDE.md](API_TESTING_GUIDE.md) for Postman login and CSRF setup.

| Method | URL | Result |
| --- | --- | --- |
| GET | `/api/expenses` | Signed-in user's expenses |
| GET | `/api/expenses/{id}` | One owned expense; 404 if missing or owned by another account |
| POST | `/api/expenses` | Create an expense (201 Created) |
| PUT | `/api/expenses/{id}` | Replace editable fields of an owned expense; 404 if missing or not owned |
| DELETE | `/api/expenses/{id}` | Delete an owned expense (204 No Content); 404 if missing or not owned |

POST and PUT JSON body (all fields except `description` are required):

```json
{
  "title": "Food",
  "amount": 250.00,
  "category": "Food",
  "date": "2026-11-12",
  "description": "Lunch"
}
```

Successful GET/POST/PUT responses contain `id`, `title`, `amount`, `category`, `date`, and `description`. They omit the linked user and credentials. Invalid bodies return 400; unauthenticated API requests return 401; missing or unowned IDs return 404.
=======
  # 💰 Personal Expense Tracker System

A Spring Boot + Thymeleaf based web application that helps users track and analyze their expenses with powerful insights. This project is designed to provide a clean, interactive, and user-friendly dashboard to manage personal finances with charts, filters, and reports.

---

## 🚀 Features

### 🔑 Authentication
- User Registration: Create a new account with secure credential storage.
- User Login: Secure login for existing users.


### 🏠 Homepage Dashboard
- 📊 Fetch Total Monthly Expenses – View monthly expense summary.
- 🔢 Number of Transactions – Quick count of total transactions in the current month.
- 🏷 Top Spending Category – Identify where you spend the most.
- 💳 Last Transaction – View the most recent transaction details.
- 📈 Category-wise Spending Chart – Visual breakdown of expenses by category.
- 🧾 Recent Transactions – List of your latest transactions at a glance.

### 🗂 Transactions
- View All Transactions: See all transactions with pagination.
- Add New Transaction: Quickly add expenses with category and amount selection.

### 🏷 Categories
- Fetch all available expense categories.
- View recent transactions under each category.
- Display total expenses category-wise.

### 📑 Reports & Analytics
- Filters:
    - Date Range (From – To)
    - View Type (Daily, Monthly, Category-wise)
    - Min / Max Amount Filter
- Insights:
    - Average Spend / Day (based on selected range)
    - Month vs Last Month Comparison (+/- %)
    - Peak Spending Day (with total amount)
- Charts:
    - Category-wise Spending (Bar Chart)
    - Daily Spending (Bar Chart)
    - Top 5 Expense Categories      
- Download Options: Export reports as PDF or Excel.


### 👤 Profile
- View Name, Email, Account Creation Date.
- View Monthly Total Transactions.
- View All-Time Total Transactions.

### 🔒 Logout
- Secure session termination with redirect to login page.


---

## 🛠️ Tech Stack

| Layer            | Technology                           |
|------------------|--------------------------------------|
| Backend          | Java 17, Spring Boot                 |
| Frontend         | HTML5, CSS3, JavaScript, Thymeleaf   |
| Build Tool       | Maven                                |
| View Engine      | Thymeleaf                            |
| Security         | Spring Security (RBAC)               |
| Database         | My Sql                               |
| Hosting          | vercel                     |
| Version Control  | Git & GitHub                         |

---

## 📂 Project Structure
```
Smart-Expense-Manager/
│
├── src/main/java/com/example/expensetracker/
│   ├── controller/    # Handles web requests & responses
│   ├── service/       # Business logic for expenses and users
│   ├── repository/    # JPA Repositories for database operations
│   └── entity/        # Expense and User entities
│
├── src/main/resources/
│   ├── templates/     # Thymeleaf HTML templates
│   └── application.properties
│
└── pom.xml
```


# 🛠️ Installation & Setup


## 1. Clone the Repository
```properties
git clone https://github.com/abhinavkanthdoi-coder/Smart-Expense-Manager-Full-Stack-Java.git
cd Smart-Expense-Manager-Full-Stack-Java
```

## 2. Configure Database
- Create a database in MySQL
- Update application.properties with your DB username & password
  ```spring.datasource.url=jdbc:mysql://localhost:3306/expense_tracker
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update
```

## 3. Build and Run

- Use the following command to run the project:

```bash
./mvnw spring-boot:run
```
## 4. Open in Browser
- Navigate to http://localhost:8080

  
## Video Preview
- soon....
## Folder Structure

```
├── Controller/           # All controllers (routes)
├── Model/                # Book.java entity
├── Service/              # Service layer interfaces and implementations
├── Repository/           # BookRepository interface (JPA)
├── config/               # Spring Security configuration
├── templates/            # Thymeleaf HTML pages
├── static/               # CSS, JavaScript, and images
└── application.properties
```
---

## 📌 Future Enhancements

- AI-based budget suggestions
- Expense prediction based on past data
- Mobile-responsive PWA support

---
## 🤝 Contributing
Contributions are welcome!
- Fork the repo
- Create a feature branch
- Submit a Pull Request

---

## 📄 License

My License – Free for learning, educational use, and personal modifications.
>>>>>>> 7ae1a439c0e5641f26d0b40af41a7865951235ee
