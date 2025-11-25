package co.edu.uptc.alerts.alert.application.kafka;

public class UserLoggedInEventDTO {

    private String userId;
    private String loginTime;

    public UserLoggedInEventDTO() {}

    public UserLoggedInEventDTO(String userId, String loginTime) {
        this.userId = userId;
        this.loginTime = loginTime;
    }

    public String getUserId() { return userId; }
    public String getLoginTime() { return loginTime; }
}
