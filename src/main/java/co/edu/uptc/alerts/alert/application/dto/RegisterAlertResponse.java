package co.edu.uptc.alerts.alert.application.dto;

public class RegisterAlertResponse {
    private boolean success;
    private String message;

    public RegisterAlertResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
}
