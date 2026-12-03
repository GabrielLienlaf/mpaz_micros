package mpaz.solicitudTicket.service;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import mpaz.solicitudTicket.model.Solicitud;
import mpaz.solicitudTicket.repository.SolicitudRepository;


@Service
@Transactional
public class SolicitudServicelmpl implements SolicitudService {
    
    private final SolicitudRepository solicitudRepository ;

    public SolicitudServicelmpl(SolicitudRepository solicitudRepo) {
        this.solicitudRepository = solicitudRepo;
    }

    @Override
    public List<Solicitud> obtenerTodas() {
        return solicitudRepository.findAll();
    }
    
    @Override
    public Optional<Solicitud> buscarPorId(Long id) {
        return solicitudRepository.findById(id);
    }

    public List<Solicitud> obtenerSolicitudes(){
        return solicitudRepository.findAll();
    }

    public Solicitud buscarId(Long id){
        return solicitudRepository.findById(id).get();
    }

    public Solicitud crearSolicitud(Solicitud unaSolicitud){
        return solicitudRepository.save(unaSolicitud);
    }

    public boolean eliminarSolicitud(Long id) {
        if (!solicitudRepository.existsById(id)) {
            return false;
        }

        solicitudRepository.deleteById(id);
        return true;
    }


}


