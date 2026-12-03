package mpaz.equipo.service;

import java.util.List;
import java.util.Optional;

import mpaz.equipo.model.Equipo;

public interface EquipoService {
    List<Equipo> obtenerTodas();
    Optional<Equipo> buscarPorId(Long id);
    Equipo crearEquipo(Equipo unEquipo);
}
