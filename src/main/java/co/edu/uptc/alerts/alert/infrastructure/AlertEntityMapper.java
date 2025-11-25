package co.edu.uptc.alerts.alert.infrastructure;

import co.edu.uptc.alerts.alert.domain.Alert;
import co.edu.uptc.alerts.alert.domain.AlertDescription;
import co.edu.uptc.alerts.alert.domain.AlertTimestamp;
import co.edu.uptc.alerts.alert.domain.EmployeeCode;

public class AlertEntityMapper {

    public static AlertEntity toEntity(Alert alert) {
        return new AlertEntity(
            alert.getTimestamp().getValue(),
            alert.getDescription().getValue(),
            alert.getEmployeeCode().getValue()
        );
    }

    public static Alert toDomain(AlertEntity entity) {
        return new Alert(
            new AlertTimestamp(entity.getTimestamp()),
            new AlertDescription(entity.getDescription()),
            new EmployeeCode(entity.getEmployeeCode())
        );
    }
}
