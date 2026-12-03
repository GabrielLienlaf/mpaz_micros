package mpaz.solicitudTicket.service;

import java.util.List;
import java.util.Optional;

import mpaz.solicitudTicket.model.Solicitud;

public interface SolicitudService {  

    List<Solicitud> obtenerTodas();
    Optional<Solicitud> buscarPorId(Long id);
    Solicitud crearSolicitud(Solicitud unaSolicitud);

}