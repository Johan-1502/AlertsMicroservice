package co.edu.uptc.alerts.alert.domain;

import co.edu.uptc.alerts.shared.domain.ValueObject;

public final class AlertDescription extends ValueObject {

    private final String value;

    public AlertDescription(String value){
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("La descripción no puede estar vacía");
        }
        this.value = value;
    }

    public String getValue(){
        return value;
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof AlertDescription)) return false;
        AlertDescription other = (AlertDescription) o;
        return value.equals(other.value);
    }

    @Override
    public int hashCode(){
        return value.hashCode();
    }
}
