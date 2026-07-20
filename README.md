# 🔗 URL Shortener

A simple and efficient URL Shortener built with **Spring Boot**, **PostgreSQL**, **Spring Data JPA**, and a responsive **HTML/CSS/JavaScript** frontend.

## 🚀 Features

- Shorten long URLs into compact links
- Redirect users to the original URL
- Generate unique short codes
- Store URLs in PostgreSQL
- RESTful API using Spring Boot
- Responsive and user-friendly interface
- Exception handling for invalid or expired URLs

## 🛠️ Tech Stack

### Backend
- Java 17+
- Spring Boot
- Spring Web
- Spring Data JPA
- Maven

### Database
- PostgreSQL

### Frontend
- HTML
- CSS
- JavaScript

## 📁 Project Structure

```
src
├── main
│   ├── java
│   │   ├── controller
│   │   ├── service
│   │   ├── repository
│   │   ├── model
│   │   ├── dto
│   │   ├── exception
│   │   └── util
│   └── resources
│       ├── static
│       └── application.properties
└── test
```

## ⚙️ Installation

### 1. Clone the repository

```bash
git clone https://github.com/RiteshBadhe/URL_SHORTNER.git
```

### 2. Navigate to the project

```bash
cd URL_SHORTNER/demo
```

### 3. Configure PostgreSQL

Create a PostgreSQL database.

Update `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/your_database
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 4. Run the application

```bash
mvn spring-boot:run
```

If port **8080** is already in use, change the server port:

```properties
server.port=8081
```

## 🌐 Usage

Open your browser:

```
http://localhost:8080
```

or

```
http://localhost:8081
```

Paste a long URL and click **Shorten** to generate a short URL.

## 📌 API Endpoints

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/api/shorten` | Create a short URL |
| GET | `/{shortCode}` | Redirect to the original URL |

> Endpoint names may vary depending on your controller implementation.

## 📷 Screenshots

Add screenshots of:
- Home Page
- Short URL Generated
- Redirect Result

## 🔮 Future Improvements

- User Authentication
- URL Expiration
- Custom Short URLs
- QR Code Generation
- Click Analytics
- Rate Limiting
- Docker Support
- Deployment on Render/Railway

## 🤝 Contributing

Contributions are welcome!

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push the branch
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License.

## 👨‍💻 Author

**Ritesh Badhe**

GitHub: https://github.com/RiteshBadhe

---

⭐ If you found this project helpful, consider giving it a star!
