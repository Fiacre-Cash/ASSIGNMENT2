# Servlet Assignments

This project contains two servlet-based assignments demonstrating core Java web development concepts.

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/assignment/servlet/
│   │       ├── LoginServlet.java        (Assignment 1)
│   │       └── RedirectServlet.java     (Assignment 2)
│   └── webapp/
│       ├── WEB-INF/
│       │   └── web.xml                 (Servlet configuration)
│       ├── index.html                  (Home page)
│       └── css/
│           └── style.css               (Styling)
```

## Build and Run

### Prerequisites
- Java 8 or higher
- Maven 3.6 or higher
- Tomcat 9 or Apache Server

### Build
```bash
mvn clean package
```

This will create a WAR file: `target/servlet-assignments.war`

### Deploy
1. Copy the WAR file to your Tomcat `webapps` directory
2. Start Tomcat
3. Access the application at: `http://localhost:8080/servlet-assignments`

## Assignment 1: Login Servlet

### Features
- Username and password input fields
- Password strength validation (minimum 8 characters)
- Dynamic response messages based on password validation

### URL
- Form page: `http://localhost:8080/servlet-assignments/login` (GET)
- Form submission: `http://localhost:8080/servlet-assignments/login` (POST)

### Responses
- **Weak Password** (< 8 characters): "Hello `<username>`, your password is weak. Try a strong one."
- **Strong Password** (≥ 8 characters): "Welcome `<username>`"

### How to Test
1. Go to the login page
2. Enter a username (e.g., "john")
3. Enter a password with fewer than 8 characters (e.g., "pass123")
4. Click Submit
5. You should see: "Hello john, your password is weak. Try a strong one."
6. Repeat with a password of 8+ characters to see the welcome message

## Assignment 2: Send Redirect

### Features
- Input field for search queries
- Fetch button to initiate redirect
- Uses `sendRedirect()` to redirect to Google Search
- URL encoding of search parameters

### URL
- Form page: `http://localhost:8080/servlet-assignments/redirect` (GET)
- Redirect handler: `http://localhost:8080/servlet-assignments/redirect?query=<search_term>` (GET)

### How to Test
1. Go to the redirect page
2. Enter a search term (e.g., "Java Servlets")
3. Click the "Fetch (Search on Google)" button
4. You will be redirected to Google with your search query
5. URL will be: `https://www.google.com/search?q=Java+Servlets`

## Servlet Configuration (web.xml)

Both servlets are configured in the `web.xml` deployment descriptor:

- **LoginServlet**: Maps to `/login` URL pattern
- **RedirectServlet**: Maps to `/redirect` URL pattern

## Technologies Used

- **Java 8**
- **Servlet API 4.0**
- **HTML5**
- **CSS3**
- **Maven 3**

## Notes

- The application uses only HTML forms and servlets (no JSP)
- Modern CSS with gradient backgrounds and smooth transitions
- Responsive design that works on mobile and desktop
- Clean and maintainable code structure
