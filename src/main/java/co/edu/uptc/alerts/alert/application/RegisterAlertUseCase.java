package co.edu.uptc.alerts.alert.application;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import co.edu.uptc.alerts.alert.domain.Alert;
import co.edu.uptc.alerts.alert.domain.AlertDescription;
import co.edu.uptc.alerts.alert.domain.AlertRepository;
import co.edu.uptc.alerts.alert.domain.AlertTimestamp;
import co.edu.uptc.alerts.alert.domain.EmployeeCode;

@Service
@Transactional
public class RegisterAlertUseCase {

    private final AlertRepository alertRepository;

    public RegisterAlertUseCase(AlertRepository alertRepository) {
        this.alertRepository = alertRepository;
    }

    public void execute(String id, String description, LocalDateTime timestamp) {

        Alert alert = new Alert(
                new AlertTimestamp(timestamp.toString()),
                new AlertDescription(description),
                new EmployeeCode(id)
        );

        alertRepository.save(alert);
    }
}
