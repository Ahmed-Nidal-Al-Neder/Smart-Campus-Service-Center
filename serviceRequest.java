package smartcampusservicecenter;

public class serviceRequest {
    private int requestId;
    private String studentName;
    private String serviceType;
    private int priority;
    private String description;

    public serviceRequest(int requestId, String studentName, String serviceType, int priority, String description) {
        this.requestId = requestId;
        this.studentName = studentName;
        this.serviceType = serviceType;
        this.priority = priority;
        this.description = description;
    }

    public int getRequestId() {
        return requestId;
    }

    public void setRequestId(int requestId) {
        this.requestId = requestId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Request ID: " + requestId +
               " | Student Name: " + studentName +
               " | Service Type: " + serviceType +
               " | Priority: " + priority +
               " | Description: " + description;
    }
}