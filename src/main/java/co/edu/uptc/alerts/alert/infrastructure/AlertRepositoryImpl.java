package co.edu.uptc.alerts.alert.infrastructure;

import org.springframework.stereotype.Repository;

import co.edu.uptc.alerts.alert.domain.Alert;
import co.edu.uptc.alerts.alert.domain.AlertRepository;

@Repository
public class AlertRepositoryImpl implements AlertRepository {

    private final AlertJpaRepository jpaRepository;

    public AlertRepositoryImpl(AlertJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public void save(Alert alert) {
        AlertEntity entity = AlertEntityMapper.toEntity(alert);
        jpaRepository.save(entity);
    }
}
