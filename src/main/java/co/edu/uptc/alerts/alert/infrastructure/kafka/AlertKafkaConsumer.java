package co.edu.uptc.alerts.alert.infrastructure.kafka;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import co.edu.uptc.alerts.alert.application.RegisterAlertUseCase;
import co.edu.uptc.alerts.alert.application.kafka.LoginAlertEventDTO;
import co.edu.uptc.alerts.alert.application.kafka.MfaRequiredEventDTO;
import co.edu.uptc.alerts.alert.application.kafka.UserLoggedInEventDTO;

@Component
public class AlertKafkaConsumer {

    private final RegisterAlertUseCase registerAlertUseCase;

    public AlertKafkaConsumer(RegisterAlertUseCase registerAlertUseCase) {
        this.registerAlertUseCase = registerAlertUseCase;
    }

    // === 1. Login exitoso ===
    @KafkaListener(topics = "user.loggedin", groupId = "alerts-service")
    public void handleSuccessfulLogin(String json) throws Exception {
        System.out.println("🎯 Mensaje recibido: " + json);
        ObjectMapper mapper = new ObjectMapper();

        UserLoggedInEventDTO event = mapper.readValue(json, UserLoggedInEventDTO.class);

        registerAlertUseCase.execute(
                event.getUserId().toString(),
                "User logged in successfully",
                LocalDateTime.parse(event.getLoginTime()));
    }

    // === 2. Alertas de intentos fallidos ===
    @KafkaListener(topics = "user.login.alert", groupId = "alerts-service")
    public void handleLoginAlerts(String json) throws Exception {
        ObjectMapper mapper = new ObjectMapper();

        LoginAlertEventDTO event = mapper.readValue(json, LoginAlertEventDTO.class);
        registerAlertUseCase.execute(
                event.getUserId(),
                event.getAlertCode(),
                LocalDateTime.parse(event.getLoginTime()));
    }

    @KafkaListener(topics = "access.alert.events", groupId = "alerts-service")
    public void handleAccessAlerts(String json) throws Exception {

        System.out.println("📩 ALERTA ACCESS recibida: " + json);

        ObjectMapper mapper = new ObjectMapper();

        Map<String, String> map = mapper.readValue(json, Map.class);

        registerAlertUseCase.execute(
                map.get("employeeId"),
                map.get("alertCode"),
                LocalDateTime.parse(map.get("accessdatetime")));
    }

    @KafkaListener(topics = "user.mfa.required", groupId = "alerts-service")
public void handleMfaRequired(String json) throws Exception {
    ObjectMapper mapper = new ObjectMapper();
    mapper.registerModule(new JavaTimeModule());
    MfaRequiredEventDTO event = mapper.readValue(json, MfaRequiredEventDTO.class);
    System.out.println("⚠️ MFA requerido para usuario: " + event.getUserId());
    System.out.println("🔢 Código MFA: " + event.getCode());
}
}
