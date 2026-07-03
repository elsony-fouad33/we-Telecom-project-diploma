public class Complaint {

    public int complaintId;
    public String description;
    public String status;
    public String date;

    public Complaint(int complaintId, String description, String status, String date) {
        this.complaintId = complaintId;
        this.description = description;
        this.status = status;
        this.date = date;
    }
    public void printDetails() {
        System.out.println("--- Complaint Data ---");
        System.out.println("ID: " + complaintId);
        System.out.println("Details: " + description);
        System.out.println("Status: " + status);
        System.out.println("Date: " + date);
    }
    public int getComplaintId() {return complaintId;}
    public void setComplaintId(int complaintId) {this.complaintId = complaintId;}

    public String getDescription() {return description;}
    public void setDescription(String description) {this.description = description;}

    public String getStatus() {return status;}
    public void setStatus(String status) {this.status = status;}

    public String getDate() {return date;}
    public void setDate(String date) {this.date = date;}
}