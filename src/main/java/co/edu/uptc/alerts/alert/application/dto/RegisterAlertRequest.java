package co.edu.uptc.alerts.alert.application.dto;

public class RegisterAlertRequest {
    private String id;
    private String description;
    private String code;

    public RegisterAlertRequest() {}

    public RegisterAlertRequest(String id, String description, String code) {
        this.id = id;
        this.description = description;
        this.code = code;
    }

    public String getId() { return id; }
    public String getDescription() { return description; }
    public String getCode() { return code; }
}
