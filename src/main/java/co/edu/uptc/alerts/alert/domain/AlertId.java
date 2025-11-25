package co.edu.uptc.alerts.alert.domain;

import java.util.UUID;
import co.edu.uptc.alerts.shared.domain.ValueObject;

public final class AlertId extends ValueObject {

    private final String value;

    public AlertId(String value){
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("AlertId no puede estar vacío");
        }
        this.value = value;
    }

    public static AlertId generate(){
        return new AlertId(UUID.randomUUID().toString());
    }

    public String getValue(){
        return value;
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (!(obj instanceof AlertId)) return false;
        AlertId other = (AlertId) obj;
        return value.equals(other.value);
    }

    @Override
    public int hashCode(){
        return value.hashCode();
    }
}
