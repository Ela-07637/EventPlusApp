# EventPlus: Your Ultimate Event Planning and Financial Management System

# 1. Project Title
EventPlus

# 2. Project Description
A Java-based application designed to make event planning and management easier and more organized. It allows event planners or administrators to enter event details, select event types, set budgets, and determine the number of attendees. The system also automatically assigns a suitable venue and event package based on the selected number of guests and target budget. In addition, it provides financial calculations to help users monitor estimated expenses and projected profit or loss.

# 3. Problem Being Addressed
Planning an event requires proper organization of customer information, event schedules, number of guests, venue selection, and budget management. Without an organized system, event planners experience difficulties in managing event information, estimating expenses, and monitoring the expected profit or loss of an event[cite: 3].

EventPlus aims to address these problems by providing a centralized desktop system that simplifies event booking, organizes scheduled events, and automates financial calculations[cite: 4, 10].

# 4. Project Objectives
To develop a Java-based Event Planning and Financial Management System that simplifies event booking, organizes scheduled events, and provides automatic financial calculations for better event management.   
The project aims to:
- Develop a user-friendly graphical interface for planning and booking events.
- Allow users to enter and manage important event details, including customer name, event title, type, budget, date, time, and duration.
- Automatically assign suitable venues and event packages based on the number of guests and target budget.Calculate estimated expenses, projected profit or loss, and profit margin.
- Display confirmed bookings and provide a financial analytics dashboard showing the total scheduled events, expected guests, and projected net margin.

# 5. Target Users
| **Target User**	| **How They Will Use the System**|
|--|--|
| **EVENT PLANNER / ORGANIZER** |	Use the application to create event bookings, enter event details, select the number of guests, and monitor estimated expenses and projected profit. |
| **EVENT ADMINISTRATOR**	| Use the system to manage booking information, review scheduled events, and monitor the overall financial performance of registered events.|

# 6. Proposed Features
- **Event Planning and Booking:** Allows users to enter customer information, event details, event type, budget, date, time, and duration.
- **Automatic Venue and Package Assignment:** Automatically assigns a suitable venue based on the number of guests and recommends an event package based on the target budget.
- **Live Booking Summary:** Displays updated event information, selected venue, package, estimated expenses, and projected profit or loss while filling out the booking form.
- **Scheduled Events Management:** Records confirmed bookings in a table with their event ID, event title, customer name, date, number of guests, package, and financial information.
- **Financial Analytics Dashboard**: Displays the total number of scheduled events, total expected guests, and combined projected net margin.

# 7. Technologies Used
The project uses the following technologies:
* **Java** – Core programming language used to build the application logic and backend systems.
* **Java Swing (`JFrame`, `JPanel`, `JButton`, `JTextField`, `JLabel`)** – Used to build the graphical user interface (GUI).
* **`DefaultTableModel`** – Used to organize and display registered event records in tabular format.
* **Java API Console** – Supported as an operational mode from the welcome screen[cite: 3, 5, 6, 7].

# 8. Team Members and Roles
| Team Member | Assigned Role |
| :--- | :--- |
| **Malabanan, Jodelle Lyka D.** | Project Leader |
| **Abdon, Princess Ela** | Project Member |
| **Beraña, Aira Gabriell** | Project Member |
| **Digno, Mary Grace** | Project Member |
[cite: 3]

## 9. OOP Concepts Demonstrated
The application is written in Java and applies object-oriented programming principles across classes such as `EventPlusApp`, `Event`, `Venue`, and `EventBooking`[cite: 5, 7].

The OOP concepts applied include:
* **Classes and Objects:** Uses `EventPlusApp` as the main class and instantiates Java Swing UI components (`JFrame`, `JPanel`, `JButton`, `JTextField`, `JLabel`).
* **Methods:** Organizes tasks and application functions into dedicated methods such as `createPlannerSection()`, `submitBooking()`, `updateLiveSummary()`, and `createAnalyticsSection()`.
* **Encapsulation:** Uses the `private` access modifier to protect sensitive variables and methods, including customer information, event details, guest count, and projected profit.
* **Inheritance:** `EventPlusApp` extends `JFrame` to inherit properties and methods for creating and managing the main application window.
* **Polymorphism:** Demonstrates method overriding through `getListCellRendererComponent()` to customize the appearance of dropdown menu items.
* **Abstraction:** Uses methods such as `submitBooking()` and `updateLiveSummary()` to hide internal registration and financial calculation processes from the user.
* **Exception Handling:** Uses `try-catch` blocks to handle invalid number formats during budget calculations and look-and-feel initialization errors.
* **Arrays / Data Handling:** Uses arrays for dropdown menu options and table column headers alongside `DefaultTableModel`[cite: 5, 6].

# 10. Instructions for Running the Program
1. Download or clone the EventPlus repository from GitHub.
2. Open the downloaded project folder in a Java IDE (such as NetBeans, IntelliJ IDEA, or Eclipse) or terminal.
3. Locate the source (`src`) folder containing the main class file `EventPlusApp.java` (along with `Event.java`, `Venue.java`, and `EventBooking.java`).
4. Compile and run `EventPlusApp.java`.
5. From the EventPlus Welcome Screen, select **Start Planning Your Event**, **View Scheduled Events**, or **Java API Console** to operate the system[cite: 7, 10].

# 12. Known Limitations
* **Payment Gateway Integration:** The application does not support actual online payments and cannot connect to services such as Stripe, PayPal, or local digital wallets.
* **Automated Client Communication:** The system lacks email or SMS notification features to automatically send booking confirmations, digital receipts, or event reminders.
* **External Calendar Synchronization:** Event schedules are stored locally within the application and cannot synchronize with external calendars such as Google Calendar, Apple Calendar, or Microsoft Outlook.
* **Visual Venue Selection:** The system relies on text-based sliders and dropdown menus rather than a photo gallery, virtual tour, or visual layout preview[cite: 10].

# 13. Future Improvements
Possible improvements for future versions include:
* Integrating online payment gateways (such as Stripe, PayPal, or local digital wallets) for deposits and balance payments.
* Adding automated email or SMS notifications for booking confirmations, digital receipts, and event reminders.
* Implementing synchronization with external calendar platforms like Google Calendar, Apple Calendar, and Microsoft Outlook.
* Adding a visual venue gallery, virtual tour, or interactive layout selector[cite: 10].

# 14. Project Contributors
**Developed by:**
VERTEX

**Team Members:**

- Abdon, Princess Ela M.
- Berana, Aira Gabriell A.
- Digno, Mary Grace Q.
- Malabanan, Jodelle Lyka D.
  
**Project:** EventPlus: Your Ultimate Event Planning and Financial Management System

**Course/Subject:** Object Oriented Programming - 101

**Academic Year:** 2026-2027
