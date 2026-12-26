✈️ SemienAir - Flight Booking Web Application
A full-stack web application that allows users to search for flights, view flight details, and book tickets. It integrates a weather service and uses a relational database for data persistence.

📋 Overview
SemienAir is a Java-based web application developed as a final project to demonstrate full-stack development skills. The application allows users to search for flights, view results, and book tickets. It integrates a weather service for the departure city and uses a MySQL database to store flight and booking information. The project was built using Spring Boot, with a focus on simplicity and effective functionality.

Key Features:

Flight Search: Search for flights by departure and destination cities.

Booking Management: Book a flight and save bookings to a database.

User Authentication: Sign-up and login functionality (credentials stored in an XML file).

Weather Integration: Displays current weather for the departure city.

Responsive UI: Uses HTML5, CSS, and Thymeleaf templates.


🚀 How to Run
Prerequisites: Java 17, Maven, and MySQL installed.

Database Setup:

Create a MySQL database (e.g., semienair_db).

Run the schema.sql script to create the flights and bookings tables.

Configure Application: Update the application.properties file with your database credentials (URL, username, password).

Build and Run:

bash
mvn spring-boot:run
Open http://localhost:8080 in your browser.

🧠 How It Works
Flight Search: The user enters a departure and destination city. The application queries the flights table and displays matching results.

Booking: The user selects a flight, logs in (or signs up), and the booking is saved to the bookings table. A confirmation page displays the flight details.

Weather Service: A web service call fetches and displays the current weather for the departure city (e.g., Oakland) on the results page.

🛠️ Technology Stack
Backend: Java, Spring Boot, Spring MVC, Spring Security.

Database: MySQL.

Frontend: HTML5, CSS, Thymeleaf.

Build Tool: Maven.

IDE: Visual Studio Code.

🔮 Future Improvements
Implement more advanced flight search options (dates, one-way/round-trip).

Add an admin panel to manage flights.

Integrate a payment gateway.

Store user credentials in a database instead of an XML file for better security.

📄 License
Released under the MIT License. See [LICENSE](LICENSE). Built as a coursework project.