package co.edu.uptc.alerts.alert.domain;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

import co.edu.uptc.alerts.shared.domain.ValueObject;

public final class AlertTimestamp extends ValueObject {
    
    private final LocalDateTime value;

    public AlertTimestamp(LocalDateTime value){
        if (value == null) {
            throw new IllegalArgumentException("Timestamp no puede ser null");
        }
        this.value = value;
    }

    public AlertTimestamp(String value){
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Timestamp no puede estar vacío");
        }
        try {
            this.value = LocalDateTime.parse(value); // ISO 8601
        } catch (DateTimeParseException e){
            throw new IllegalArgumentException("Formato inválido de timestamp. Debe ser ISO 8601 (ej: 2025-11-23T13:45:10)");
        }
    }

    public static AlertTimestamp now(){
        return new AlertTimestamp(LocalDateTime.now());
    }

    public LocalDateTime getValue(){
        return value;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof AlertTimestamp)) return false;
        AlertTimestamp other = (AlertTimestamp) obj;
        return value.equals(other.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
