package co.edu.uptc.alerts.alert.domain;

import co.edu.uptc.alerts.shared.domain.ValueObject;

public final class AlertId extends ValueObject {

    private final Long value;

    public AlertId(Long value){
        this.value = value;
    }

    public Long getValue(){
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
