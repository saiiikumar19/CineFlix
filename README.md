# 🎬 CineFlix

<p align="center">
  <strong>A full-stack movie discovery and recommendation web application built with Java, JSP, Servlets, JDBC, MySQL, and the TMDB API.</strong>
</p>

<p align="center">
  Discover trending movies, search your favorites, manage your personal wishlist, and get AI-powered movie recommendations.
</p>

---

## 🚀 Project Overview

CineFlix is a full-stack movie web application developed using Java Enterprise technologies. It integrates the TMDB API to provide real-time movie information and allows users to browse trending movies, search for specific titles, view detailed movie information, maintain a personal wishlist, and receive AI-assisted movie recommendations.

The project follows the MVC (Model–View–Controller) architecture, making the application modular, maintainable, and scalable while demonstrating backend development, database integration, and third-party API consumption.

## ✨ Features

### 🎬 Movie Discovery

* 🔍 Search movies by title using the TMDB API
* 📈 Browse trending movies
* ⭐ Explore top-rated movies
* 🎥 View detailed movie information including posters, ratings, release date, genres, and overview
* 🖼️ High-quality movie posters and artwork

---

### 🤖 AI Movie Assistant

* 💬 Interactive AI-powered movie assistant
* 🧠 Personalized movie recommendations
* 🎯 Natural language movie suggestions
* ⚡ Powered by a locally running Ollama Large Language Model (LLM)

---

### 👤 User Management

* 🔐 Secure user registration and login
* 👤 User profile management
* 🚪 Logout functionality
* 🔒 Session-based authentication

---

### ❤️ Wishlist

* ➕ Add movies to your wishlist
* ❌ Remove movies from your wishlist
* 📚 Maintain a personalized watchlist

---

### ⚙️ Application Highlights

* 🏗️ MVC architecture
* 🌐 TMDB API integration
* 🗄️ MySQL database connectivity using JDBC
* 📦 Maven project structure
* 🚀 Java Servlets and JSP based web application
* 🎨 Responsive and user-friendly interface

---

# 🛠️ Tech Stack

## 💻 Languages

* Java
* SQL
* HTML5
* CSS3
* JavaScript

---

## ⚙️ Backend

* Java Servlets
* JSP (JavaServer Pages)
* JDBC

---

## 🎨 Frontend

* HTML5
* CSS3
* JavaScript
* JSP

---

## 🗄️ Database

* MySQL

---

## 🤖 AI

* Ollama (Local Large Language Model)

---

## 🎬 External API

* TMDB (The Movie Database API)

---

## 📦 Build Tool

* Apache Maven

---

## 🌐 Web Server

* Apache Tomcat

---

## 🛠️ Development Tools

* Eclipse IDE
* Git
* GitHub

---

# 🏗️ System Architecture

CineFlix follows the **Model-View-Controller (MVC)** architecture, which separates the application into distinct layers for better maintainability, scalability, and code organization.

```text
                           User
                             │
                             ▼
                    Browser (Client)
                             │
                             ▼
                     JSP Pages (View)
                             │
                             ▼
                 Servlet Controllers
                             │
          ┌──────────────────┼──────────────────┐
          │                  │                  │
          ▼                  ▼                  ▼
     DAO Layer          TMDB Service      Ollama Service
          │                  │                  │
          ▼                  ▼                  ▼
   MySQL Database      TMDB REST API      Local Ollama LLM
```

### 🔄 Request Flow

1. The user interacts with the application through JSP pages.
2. Requests are handled by Java Servlets acting as controllers.
3. Business logic is delegated to the appropriate service or DAO layer.
4. The application retrieves:

   * Movie data from the **TMDB API**
   * User information and wishlists from the **MySQL database**
   * AI recommendations from the **local Ollama LLM**
5. The processed response is sent back to the JSP pages and displayed to the user.

### 🏛️ Design Pattern

The project follows the **MVC (Model–View–Controller)** architecture:

* **Model** → Java Beans, DAO classes, Database
* **View** → JSP, HTML, CSS, JavaScript
* **Controller** → Java Servlets

This separation of concerns improves code maintainability, modularity, and scalability.

---

# 📂 Project Structure

```text
CineFlix
│
├── src
│   ├── ai
│   │   ├── OllamaService.java
│   │   ├── MovieSuggestion.java
│   │   └── ...
│   │
│   ├── dao
│   │   ├── MovieDAO.java
│   │   ├── WishlistDAO.java
│   │   ├── UserDAO.java
│   │   └── ...
│   │
│   ├── db
│   │   ├── DBConnection.java
│   │   └── ...
│   │
│   ├── model
│   │   ├── Movie.java
│   │   ├── User.java
│   │   ├── Wishlist.java
│   │   └── ...
│   │
│   ├── servlet
│   │   ├── LoginServlet.java
│   │   ├── RegisterServlet.java
│   │   ├── SearchServlet.java
│   │   ├── MovieDetailsServlet.java
│   │   ├── WishlistServlet.java
│   │   ├── MovieAssistantServlet.java
│   │   └── ...
│   │
│   ├── service
│   │   ├── TMDBService.java
│   │   └── ...
│   │
│   └── utils
│
├── WebContent
│   ├── css
│   ├── js
│   ├── images
│   ├── WEB-INF
│   ├── index.jsp
│   ├── login.jsp
│   ├── signup.jsp
│   ├── wishlist.jsp
│   ├── search.jsp
│   └── ...
│
├── database
│   ├── schema.sql
│   └── sample_data.sql
│
├── .gitignore
├── README.md
└── pom.xml
```

### 📌 Folder Description

| Folder        | Purpose                                       |
| ------------- | --------------------------------------------- |
| `ai/`         | AI recommendation logic using Ollama          |
| `dao/`        | Database access layer                         |
| `db/`         | Database connection management                |
| `model/`      | Java model (POJO) classes                     |
| `servlet/`    | Controller layer handling HTTP requests       |
| `service/`    | Business logic and TMDB API integration       |
| `WebContent/` | JSP pages, CSS, JavaScript, and static assets |
| `database/`   | SQL scripts for database setup                |

---

# 📸 Application Screenshots

## 🏠 Home Page

![Home Page](screenshots/home.png)

---

## 🔐 Login Page

![Login Page](screenshots/login.png)

---

## 📝 Registration Page

![Registration Page](screenshots/signup.png)

---

## 🔍 Movie Search

![Movie Search](screenshots/search.png)

---

## 🎬 Movie Details

![Movie Details](screenshots/movie-details.png)

---

## ❤️ Wishlist

![Wishlist](screenshots/wishlist.png)

---

## 🤖 AI Movie Assistant

![AI Assistant](screenshots/ai-assistant.png)

## 🤖 User Profile

![User Profile](screenshots/user-profile.png)

---

# 🤝 Contributing

Contributions are welcome!

If you have suggestions, bug fixes, or feature improvements:

1. Fork the repository.
2. Create a new branch.
3. Commit your changes.
4. Push the branch.
5. Open a Pull Request.

Please make sure your code follows the existing project structure and coding conventions.

---

# 🔒 Security

- Sensitive credentials such as API keys should never be committed to the repository.
- Replace the placeholder API key with your own TMDB API key before running the application.
- Database credentials should be configured locally.
- Ollama runs locally and is not exposed publicly.

---

# 📄 License

This project is licensed under the MIT License.

See the LICENSE file for more details.

---

# 🙏 Acknowledgements

Special thanks to the following technologies and communities:

- TMDB API
- Ollama
- Apache Tomcat
- Apache Maven
- MySQL
- Eclipse IDE
- Java Community

---

# 👨‍💻 Author

**Sai Kumar**

💼 Aspiring Software Engineer

- GitHub: https://github.com/saiiikumar19
- LinkedIn: https://www.linkedin.com/in/ganji-venkata-durga-sai-kumar?utm_source=share_via&utm_content=profile&utm_medium=member_android
- Email: gvdsaikumar19@gmail.com

If you found this project useful, consider giving it a ⭐ on GitHub.