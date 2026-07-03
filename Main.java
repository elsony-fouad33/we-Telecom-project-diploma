import java.util.Scanner;

public class Main {

    static Scanner scan = new Scanner(System.in);
    static int complaintCounter = 1;
    static int bookingCounter = 1;

    public static void main(String[] args) {

        while (true) {
            showMenu();
            int choice = scan.nextInt();
            scan.nextLine();

            switch (choice) {
                case 1:
                    residentMenu();
                    break;
                case 2:
                    adminMenu();
                    break;
                case 3:
                    technicianMenu();
                    break;
                case 4:
                    serviceRequestMenu();
                    break;
                case 5:
                    facilityMenu();
                    break;
                case 6:
                    complaintMenu();
                    break;
                case 7:
                    bookingMenu();
                    break;
                case 0:
                    System.out.println("Program Ended");
                    scan.close();
                    return;
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    public static void showMenu() {
        System.out.println("\n===== MENU =====");
        System.out.println("1- Resident");
        System.out.println("2- Admin");
        System.out.println("3- Technician");
        System.out.println("4- Service Request");
        System.out.println("5- Facility");
        System.out.println("6- Complaint");
        System.out.println("7- Booking");
        System.out.println("0- Exit");
        System.out.print("Choose: ");
    }

    public static void residentMenu() {
        System.out.println("----- Resident -----");

        System.out.print("Enter name: ");
        String name = scan.nextLine();

        System.out.print("Enter phone: ");
        int phone = scan.nextInt();
        scan.nextLine();

        System.out.print("Enter email: ");
        String email = scan.nextLine();

        System.out.print("Enter apartment number: ");
        int apartment = scan.nextInt();
        scan.nextLine();

        Resident resident = new Resident(name, phone, email, 1234, 1, apartment);
        resident.enterdetails();
    }

    public static void adminMenu() {
        System.out.println("----- Admin -----");

        System.out.print("Enter admin name: ");
        String name = scan.nextLine();

        System.out.print("Enter phone: ");
        int phone = scan.nextInt();
        scan.nextLine();

        System.out.print("Enter email: ");
        String email = scan.nextLine();

        if (!email.contains("@admin")) {
            System.out.println("Access denied!");
            return;
        }

        Admin admin = new Admin(name, phone, email, 1111, 1);

        System.out.println("Login successful");
        admin.generateReports();
    }

    public static void technicianMenu() {
        System.out.println("----- Technician -----");

        System.out.print("Enter name: ");
        String name = scan.nextLine();

        System.out.print("Enter phone: ");
        int phone = scan.nextInt();
        scan.nextLine();

        System.out.print("Enter email: ");
        String email = scan.nextLine();

        System.out.println("Choose specialization:");
        System.out.println("1- Electricity");
        System.out.println("2- Plumbing");
        System.out.println("3- Air Conditioning");
        System.out.println("4- Internet / Network");
        System.out.println("5- Elevator Maintenance");
        System.out.println("6- Security Systems");
        System.out.println("7- Painting Service");
        System.out.println("8- Cleaning Service");
        System.out.println("9- Fire Safety");
        System.out.print("Choose: ");

        int choice = scan.nextInt();
        scan.nextLine();

        String spec;

        switch (choice) {
            case 1:
                spec = "Electricity";
                break;
            case 2:
                spec = "Plumbing";
                break;
            case 3:
                spec = "Air Conditioning";
                break;
            case 4:
                spec = "Internet / Network";
                break;
            case 5:
                spec = "Elevator Maintenance";
                break;
            case 6:
                spec = "Security Systems";
                break;
            case 7:
                spec = "Painting Service";
                break;
            case 8:
                spec = "Cleaning Service";
                break;
            case 9:
                spec = "Fire Safety";
                break;
            default:
                System.out.println("Invalid specialization");
                return;
        }

        Technicain tech =
                new Technicain(true, name, phone, email, 2222, 3, spec);

        System.out.println("Welcome Technician: " + tech.name);
        System.out.println("Specialization: " + tech.specialization);
        System.out.println("Availability: " + tech.availablity);
    }

    public static void serviceRequestMenu() {
        System.out.println("----- Service Request -----");

        System.out.print("Enter Request ID: ");
        int id = scan.nextInt();
        scan.nextLine();

        System.out.print("Enter Request Type: ");
        String type = scan.nextLine();

        System.out.print("Enter Date: ");
        String date = scan.nextLine();

        System.out.print("Enter Description: ");
        String desc = scan.nextLine();

        System.out.print("Enter Status: ");
        String status = scan.nextLine();

        System.out.print("Enter Priority: ");
        String priority = scan.nextLine();

        ServiceRequest request =
                new ServiceRequest(id, type, date, desc, status, priority);

        System.out.println("Request Created Successfully");
        System.out.println("ID: " + request.getRequestId());
    }

    public static void facilityMenu() {
        System.out.println("----- Facility Booking -----");

        System.out.println("Choose Facility:");
        System.out.println("1- Gym");
        System.out.println("2- Swimming Pool");
        System.out.println("3- Meeting Room");
        System.out.println("4- Parking");
        System.out.print("Choose: ");

        int choice = scan.nextInt();
        scan.nextLine();
        Facility f;
        switch (choice) {
            case 1:
                f = new Facility(1, "Gym", "Sports", true);
                break;
            case 2:
                f = new Facility(2, "Swimming Pool", "Sports", true);
                break;
            case 3:
                f = new Facility(3, "Meeting Room", "Business", true);
                break;
            case 4:
                f = new Facility(4, "Parking", "Service", true);
                break;
            default:
                System.out.println("Invalid choice");
                return;
        }

        System.out.println("\nFacility Selected:");
        System.out.println("ID: " + f.getFacilityId());
        System.out.println("Name: " + f.getName());
        System.out.println("Type: " + f.getType());
        System.out.println("Available: " + f.isAvailability());
    }

    public static void complaintMenu() {
        System.out.println("----- Complaint -----");

        System.out.print("Enter Description: ");
        String desc = scan.nextLine();

        System.out.print("Enter Date: ");
        String date = scan.nextLine();

        Complaint complaint =
                new Complaint(complaintCounter, desc, "Pending", date);

        complaintCounter++;
        complaint.printDetails();
    }

    public static void bookingMenu() {
        System.out.println("----- Booking -----");

        System.out.print("Enter Date: ");
        String date = scan.nextLine();

        System.out.print("Enter Time: ");
        String time = scan.nextLine();

        Booking booking =
                new Booking(bookingCounter, date, time, "Available");

        bookingCounter++;
        booking.printBookingDetails();
    }
}
