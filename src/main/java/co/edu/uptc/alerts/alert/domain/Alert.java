package co.edu.uptc.alerts.alert.domain;

import co.edu.uptc.alerts.shared.domain.AggregateRoot;

public class Alert extends AggregateRoot<AlertId> {

    private final AlertId id;
    private final AlertTimestamp timestamp;
    private final AlertDescription description;
    private final EmployeeCode code;

    public Alert(AlertId id, AlertTimestamp timestamp, AlertDescription description, EmployeeCode code) {
        super(id);
        this.id = id;
        this.timestamp = timestamp;
        this.description = description;
        this.code = code;
    }

    public AlertId getId() {
        return id;
    }

    public AlertTimestamp getTimestamp() {
        return timestamp;
    }

    public AlertDescription getDescription() {
        return description;
    }

    public EmployeeCode getEmployeeCode() {
        return code;
    }
}
