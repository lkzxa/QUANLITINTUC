# QLTinTuc - XYZ News

QLTinTuc is a Java web application for managing and publishing news articles. The project was built as a university coursework project and demonstrates a classic Servlet/JSP application with authentication, role-based administration, CRUD features, MySQL persistence, file upload, cookies, sessions, and newsletter email notifications.

## Features

- Public home page with featured news, newest news, and most-viewed news.
- News listing page with category filtering.
- News detail page with related articles and view-count tracking.
- Recently viewed articles stored with browser cookies.
- Newsletter registration for readers.
- Login/logout with session-based authentication.
- Admin dashboard for managing news articles.
- Role-based access:
  - Admin can manage news, categories, users, and newsletter subscribers.
  - Reporter can manage only their own news articles.
- Image/video upload for news content.
- Email notification to active newsletter subscribers when a new article is published.

## Tech Stack

- Java 11
- Jakarta Servlet API
- JSP and JSTL
- JDBC
- MySQL
- Maven
- Apache Commons IO
- Jakarta Mail
- Apache Tomcat 10 or another Jakarta-compatible servlet container

## Project Structure

```text
src/main/java
  controller/          Public servlets, filters, login/logout
  controller/admin/    Admin servlets
  dao/                 JDBC data access classes
  entity/              Data model classes
  util/                Password, upload, and email helpers

src/main/webapp
  WEB-INF/views/       JSP pages
  css/                 Application styles

database.sql           MySQL schema and sample data
pom.xml                Maven configuration
```

## Database Setup

1. Create the database and sample data:

```sql
SOURCE database.sql;
```

2. Default local database configuration is in `src/main/java/dao/DBConnection.java`:

```text
Database: QLTinTuc
User: root
Password: empty
```

Update this file if your local MySQL credentials are different.

## Sample Accounts

| Role | Email | Password |
| --- | --- | --- |
| Admin | `admin@xyz.com` | `admin123` |
| Reporter | `phong@xyz.com` | `reporter123` |
| Reporter | `lan@xyz.com` | `reporter123` |

## Run Locally

1. Install Java 11, Maven, MySQL, and Tomcat 10.
2. Import `database.sql` into MySQL.
3. Build the WAR file:

```bash
mvn clean package
```

4. Deploy `target/QLTinTuc.war` to Tomcat.
5. Open the application:

```text
http://localhost:8080/QLTinTuc/home
```

## Newsletter Email Configuration

Email sending uses Gmail SMTP through environment variables:

```bash
SMTP_FROM_EMAIL=your-email@gmail.com
SMTP_APP_PASSWORD=your-google-app-password
```

If these variables are not configured, the app will skip sending newsletter emails and continue running normally.

## Main Routes

| Route | Description |
| --- | --- |
| `/home` | Public home page |
| `/tin-tuc` | News list |
| `/chi-tiet?id=...` | News detail |
| `/dang-ky-tin` | Newsletter registration |
| `/dang-nhap` | Login |
| `/dang-xuat` | Logout |
| `/admin/tin-tuc` | Manage news |
| `/admin/loai-tin` | Manage categories |
| `/admin/nguoi-dung` | Manage users |
| `/admin/newsletter` | Manage newsletter subscribers |

## Notes

This is an educational project. For production use, password hashing should be upgraded from MD5 to BCrypt or Argon2, database credentials should be externalized, and security validation should be hardened.
