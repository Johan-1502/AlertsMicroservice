package co.edu.uptc.alerts.alert.application.kafka;

public class MfaRequiredEventDTO {

    private String userId;
    private String code;

    public MfaRequiredEventDTO(String userId, String code) {
        this.userId = userId;
        this.code = code;
    }

    public MfaRequiredEventDTO() {
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

}
