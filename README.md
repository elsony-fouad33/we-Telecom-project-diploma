-Smart Residential Compound Management System

This project is a Java-based management system designed to simulate daily operations inside a smart residential compound. The system supports three main user roles: Resident, Admin, and Technician. Each role has specific responsibilities and permissions to ensure efficient management of compound services, maintenance requests, complaints, and facility reservations.
                      ////////////////////////////////////////////
Classes Description
User Class:

The User class is the parent (superclass) for all system users. It stores common user information shared across different user types.

Attributes:

Name
Phone Number
Email
Password
ID

This class provides the basic structure for Resident, Admin, and Technician classes.
////////////////////////////////////////////////////////////////////////////////////
Resident Class :

The Resident class represents people living in the compound and extends the User class.

Responsibilities:

Enter and validate personal details
Submit complaints and service requests
Make facility bookings
View notifications and service updates

Attributes:

Resident Name
Apartment Number
Resident Email
Admin Class

The Admin class represents the compound administrator and extends the User class.

Responsibilities:

Manage residents and system users
Track complaints and service requests
Generate reports
Monitor overall system activity

The admin controls major system operations and ensures smooth management of the compound.
///////////////////////////////////////////////////////////
Technician Class :

The Technician class represents maintenance staff responsible for solving technical issues.

Responsibilities:

Handle resident service requests
Perform maintenance services
Work according to specialization
Update service request status

Attributes:

Specialization
Availability Status

Supported specializations include:

Electricity
Plumbing
Air Conditioning
Network
Security Systems
ServiceRequest Class

The ServiceRequest class represents maintenance or service requests submitted by residents within the compound.

Responsibilities:

Store service request details
Track request progress and status
Manage request priority levels
Allow updates to request information

Attributes:

Request ID
Request Type
Request Date
Description
Priority
Status

Supported request types may include:

Electrical Repair
Plumbing Repair
Internet Issues
Security Problems

Priority levels may include:

Low
Medium
High
Urgent

Status may include:

Pending
In Progress
Completed
Closed
 /////////////////////////////////////////
Facility Class:

The Facility class represents shared facilities available inside the residential compound.
Responsibilities:

Store facility information
Manage facility availability
Support facility booking operations
Allow facility details to be updated

Attributes:

Facility ID
Facility Name
Facility Type
Availability Status

Examples of facilities include:

Swimming Pool
Gym
Parking Area
Club House
Meeting Room

Availability is stored as a boolean value:

true → Available
false → Not Available
/////////////////////////////////////////////////////////
Complaint Class :

The Complaint class represents complaints submitted by residents regarding services or issues inside the compound.

Responsibilities:

Store complaint information
Track complaint status
Display complaint details
Help administrators monitor reported issues

Attributes:

Complaint ID
Description
Status
Date

Complaint status may include:

Pending
In Progress
Resolved
Closed

The class also includes a method to print complaint details in a readable format.
///////////////////////////////////////////////////////////
Booking Class :

The Booking class manages facility reservations made by residents.
Responsibilities:

Store booking details
Track booking status
Manage reservation schedules
Display booking information

Attributes:

Booking ID
Booking Date
Booking Time
Status

Booking status may include:

Confirmed
Pending
Cancelled
Completed

The class includes a method for printing booking details in a structured format.
///////////////////////////////////////////////////////////////////
Main Class:

The Main class is the entry point of the application.

Responsibilities:

Display system menus
Allow role selection (Resident / Admin / Technician)
Handle user input
Control application flow using loops and switch cases
Features
Role-based access control
Input validation
Complaint management
Service request tracking
Facility booking system
Report generation
Continuous menu-driven interaction
