package mpaz.detalleSolicitud.service;

import java.util.List;
import java.util.Optional;

import mpaz.detalleSolicitud.model.DSolicitud;

public interface DSolicitudService {
   

    List<DSolicitud> obtenerTodos();
    Optional<DSolicitud> buscarPorId(Long id);
    DSolicitud crearSolicitud(DSolicitud unaSolicitud);

}