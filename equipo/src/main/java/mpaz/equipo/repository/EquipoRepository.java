package mpaz.equipo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mpaz.equipo.model.Equipo;

@Repository
public interface EquipoRepository  extends JpaRepository<Equipo, Long> {
    
}
