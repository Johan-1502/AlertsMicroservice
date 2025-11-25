package co.edu.uptc.alerts.alert.infrastructure;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AlertJpaRepository extends JpaRepository<AlertEntity, String> {
}
