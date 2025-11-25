package co.edu.uptc.alerts.alert.domain;

import co.edu.uptc.alerts.shared.domain.ValueObject;

public final class EmployeeCode extends ValueObject {

    private final String value;

    public EmployeeCode(String value){
        this.value = value;
    }

    public String getValue(){
        return value;
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof EmployeeCode)) return false;
        EmployeeCode other = (EmployeeCode) o;
        return value.equals(other.value);
    }

    @Override
    public int hashCode(){
        return value.hashCode();
    }
}
