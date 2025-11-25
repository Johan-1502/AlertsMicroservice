package co.edu.uptc.alerts.alert.domain;

import co.edu.uptc.alerts.shared.domain.AggregateRoot;

public class Alert extends AggregateRoot<AlertId> {

    private final AlertTimestamp timestamp;
    private final AlertDescription description;
    private final EmployeeCode code;

    public Alert(AlertTimestamp timestamp, AlertDescription description, EmployeeCode code) {
        super(null);
        this.timestamp = timestamp;
        this.description = description;
        this.code = code;
    }

    public void assignId(Long id) {
        this.id = new AlertId(id);
    }

    @Override
    public AlertId getId() {
        return new AlertId(id.getValue());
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
