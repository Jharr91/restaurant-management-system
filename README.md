# Restaurant Management System

A Java desktop application for managing common restaurant operations, including
employee authentication, table assignments, customer orders, employee management,
and activity logging.

This application was originally developed as a university team project for a
Software Engineering course. I served as the primary developer and implemented
the Java application codebase.

## Features

### Employee Authentication
- Employee login using an ID and password
- Role-based access for managers, waiters, and cooks
- Logging of successful and failed login attempts

### Manager Functionality
- Manage restaurant employees
- Add and edit employee information
- Assign tables to waiters
- Manage restaurant table information
- Save employee and table changes to persistent storage

### Waiter Functionality
- View assigned restaurant tables
- View table status
- Add menu items to customer orders
- View orders for individual tables
- Mark tables as occupied, dirty, or open
- Log order activity

### Data Persistence
The application uses text files to store and retrieve:
- Employee accounts and roles
- Waiter table assignments
- Restaurant menu items
- Table information and status
- Employee activity logs

## Technologies

- Java
- Java Swing
- Object-Oriented Programming
- Java Collections
- File I/O
- Event-driven GUI programming
- Git / GitHub

## Project Structure

`src/`
- `Employee.java` - Base employee class
- `Manager.java`, `Waiter.java`, `Cook.java` - Employee role classes
- `Login.java` - Employee authentication
- `LoginFrame.java` - Login GUI
- `ManagerFrame.java` - Manager interface
- `WaiterFrame.java` - Waiter and order interface
- `FileManager.java` - Data loading and persistence
- `ActivityLogger.java` - Application activity logging
- `MenuItem.java` - Restaurant menu item model
- `Order.java` - Customer order model
- `Table.java` - Restaurant table model

`data/`
- `employees.txt`
- `menu.txt`
- `tables.txt`
- `activity_log.txt`

## Demo Accounts

Example accounts are included in `data/employees.txt`.

Manager:

Employee ID: `M10001`  
Password: `pass123`

Waiter:

Employee ID: `W10001`  
Password: `pass123`

> The credentials included in this repository are demonstration data only and
> are not intended to represent secure production authentication.

## Running the Project

1. Clone the repository.
2. Open the project in IntelliJ IDEA or another Java IDE.
3. Ensure the `data` directory is located in the project root.
4. Run `Main.java`.
5. Log in using one of the demo employee accounts.

## What I Learned

This project gave me experience designing a multi-class Java application and
connecting a graphical user interface to application logic and persistent data.

I gained experience with object-oriented design, inheritance, Java Swing,
event-driven programming, collections, file I/O, authentication logic, and
coordinating multiple components within a larger software project.

## Future Improvements

- Replace plaintext passwords with secure password hashing
- Move application data from text files to a relational database
- Separate GUI, business logic, and data-access responsibilities
- Add automated unit tests
- Improve input validation and error handling
- Expand order persistence and kitchen functionality