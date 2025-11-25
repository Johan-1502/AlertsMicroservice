package co.edu.uptc.alerts.alert.infrastructure;

import co.edu.uptc.alerts.alert.domain.*;

public class AlertEntityMapper {

    public static AlertEntity toEntity(Alert alert) {
        return new AlertEntity(
            alert.getId().getValue(),
            alert.getTimestamp().getValue(),
            alert.getDescription().getValue(),
            alert.getEmployeeCode().getValue()
        );
    }

    public static Alert toDomain(AlertEntity entity) {
        return new Alert(
            new AlertId(entity.getId()),
            new AlertTimestamp(entity.getTimestamp()),
            new AlertDescription(entity.getDescription()),
            new EmployeeCode(entity.getEmployeeCode())
        );
    }
}
