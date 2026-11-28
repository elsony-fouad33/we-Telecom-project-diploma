# Smart Residential Compound Management System

## Project Overview

The **Smart Residential Compound Management System** is a Java-based application designed to simulate and manage daily operations within a smart residential compound.

The system supports three main user roles: **Resident, Admin, and Technician**. Each role has specific responsibilities and permissions to ensure efficient management of compound services, maintenance requests, complaints, and facility reservations.

---

## 1. Classes Description

### 1.1 User Class

The `User` class is the parent (superclass) of all system users. It stores common information shared across different user types.

**Attributes:**
- Name
- Phone Number
- Email
- Password
- ID

This class provides the basic structure for the `Resident`, `Admin`, and `Technician` classes.

### 1.2 Resident Class

The `Resident` class represents individuals living within the residential compound and extends the `User` class.

**Responsibilities:**
- Enter and validate personal information.
- Submit complaints and service requests.
- Make facility bookings.
- View notifications and service updates.

**Attributes:**
- Resident Name
- Apartment Number
- Resident Email

### 1.3 Admin Class

The `Admin` class represents the compound administrator and extends the `User` class.

**Responsibilities:**
- Manage residents and system users.
- Track complaints and service requests.
- Generate administrative reports.
- Monitor overall system activity.

The Admin is responsible for managing major system operations and ensuring smooth compound management.

### 1.4 Technician Class

The `Technician` class represents maintenance staff responsible for resolving technical issues within the compound.

**Responsibilities:**
- Handle resident service requests.
- Perform maintenance services.
- Work according to assigned specialization.
- Update service request statuses.

**Attributes:**
- Specialization
- Availability Status

**Supported Specializations:**
- Electricity
- Plumbing
- Air Conditioning
- Network
- Security Systems

### 1.5 ServiceRequest Class

The `ServiceRequest` class represents maintenance or service requests submitted by residents.

**Responsibilities:**
- Store service request details.
- Track request progress and status.
- Manage request priority levels.
- Allow updates to request information.

**Attributes:**
- Request ID
- Request Type
- Request Date
- Description
- Priority
- Status

**Supported Request Types:**
- Electrical Repair
- Plumbing Repair
- Internet Issues
- Security Problems

**Priority Levels:**
- Low
- Medium
- High
- Urgent

**Request Statuses:**
- Pending
- In Progress
- Completed
- Closed

### 1.6 Facility Class

The `Facility` class represents shared facilities available within the residential compound.

**Responsibilities:**
- Store facility information.
- Manage facility availability.
- Support facility booking operations.
- Allow facility details to be updated.

**Attributes:**
- Facility ID
- Facility Name
- Facility Type
- Availability Status

**Examples of Facilities:**
- Swimming Pool
- Gym
- Parking Area
- Club House
- Meeting Room

The availability status is stored as a Boolean value:
- `true` → Available
- `false` → Not Available

### 1.7 Complaint Class

The `Complaint` class represents complaints submitted by residents regarding services or issues within the compound.

**Responsibilities:**
- Store complaint information.
- Track complaint status.
- Display complaint details.
- Help administrators monitor reported issues.

**Attributes:**
- Complaint ID
- Description
- Status
- Date

**Complaint Statuses:**
- Pending
- In Progress
- Resolved
- Closed

The class also includes a method to print complaint details in a readable format.

### 1.8 Booking Class

The `Booking` class manages facility reservations made by residents.

**Responsibilities:**
- Store booking details.
- Track booking status.
- Manage reservation schedules.
- Display booking information.

**Attributes:**
- Booking ID
- Booking Date
- Booking Time
- Status

**Booking Statuses:**
- Confirmed
- Pending
- Cancelled
- Completed

The class includes a method to print booking details in a structured format.

### 1.9 Main Class

The `Main` class serves as the entry point of the application.

**Responsibilities:**
- Display system menus.
- Allow role selection (Resident / Admin / Technician).
- Handle user input.
- Control application flow using loops and switch statements.

---

## 2. Main Features

The system provides the following features:

1. **Role-Based Access Control:** Different permissions and functionalities for Residents, Admins, and Technicians.
2. **Input Validation:** Validate user input and personal information.
3. **Complaint Management:** Submit, track, and manage resident complaints.
4. **Service Request Tracking:** Create and monitor maintenance requests.
5. **Facility Booking System:** Manage reservations for shared compound facilities.
6. **Report Generation:** Allow administrators to generate reports.
7. **Menu-Driven Interaction:** Provide continuous interaction through menus and application loops.

---

## 3. Object-Oriented Programming Concepts

The project applies fundamental Object-Oriented Programming (OOP) concepts:

- **Inheritance:** `Resident`, `Admin`, and `Technician` extend the `User` superclass.
- **Encapsulation:** Classes organize their attributes and methods to manage data.
- **Abstraction:** Each class represents a specific entity and its responsibilities.
- **Polymorphism:** Can be implemented through shared methods and specialized behavior across user subclasses.

---

## 4. Technologies Used

- **Programming Language:** Java
- **Programming Concepts:** Object-Oriented Programming (OOP)
- **Application Type:** Console-Based Application
