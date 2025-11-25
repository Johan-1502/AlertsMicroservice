package co.edu.uptc.alerts.alert.application.kafka;

import java.time.LocalDateTime;

public class LoginAlertEventDTO {

    private String userId;
    private String loginTime;
    private String alertCode;

    public LoginAlertEventDTO() {}

    public LoginAlertEventDTO(String userId, String loginTime, String alertCode) {
        this.userId = userId;
        this.loginTime = loginTime;
        this.alertCode = alertCode;
    }

    public String getUserId() { return userId; }
    public String getLoginTime() { return loginTime; }
    public String getAlertCode() { return alertCode; }
}
