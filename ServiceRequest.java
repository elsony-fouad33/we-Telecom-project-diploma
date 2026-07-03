public class ServiceRequest {
    private int requestId;
    private String requestType;
    private String description;
    private String priority;
    private String status;
    private String requestDate;

    public ServiceRequest(int requestId, String requestType, String requestDate, String description, String status, String priority) {
        this.requestId = requestId;
        this.requestType = requestType;
        this.requestDate = requestDate;
        this.description = description;
        this.priority = priority;
        this.status = status;
    }

    public int getRequestId() {return requestId;}
    public String getRequestType() {return requestType;}

    public String getDescribtion() {return description;}

    public String getPriority() {return priority;}

    public String getStatus() {return status;}

    public String getRequestData() {return requestDate;}

    public void setDescription(String description) {this.description = description;}

    public void setRequestType(String requestType) {
        this.requestType = requestType;
    }

    public void setRequestData(String requestDate) {
        this.requestDate = requestDate;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}
