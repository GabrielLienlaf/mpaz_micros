package mpaz.detalleSolicitud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mpaz.detalleSolicitud.model.DSolicitud;


@Repository
public interface DSolicitudRepository extends JpaRepository<DSolicitud, Long> {
    
}
