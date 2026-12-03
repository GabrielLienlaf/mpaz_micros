package mpaz.detalleSolicitud.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;



import jakarta.transaction.Transactional;
import mpaz.detalleSolicitud.model.DSolicitud;
import mpaz.detalleSolicitud.repository.DSolicitudRepository;


@Service
@Transactional
public class DSolicitudServicelmpl implements DSolicitudService {

    private final DSolicitudRepository dSolicitudRepository ;

    public DSolicitudServicelmpl(DSolicitudRepository dSolicitudRepo) {
        this.dSolicitudRepository = dSolicitudRepo;
    }

    @Override
    public List<DSolicitud> obtenerTodos() {
        return dSolicitudRepository.findAll();
    }
    
    @Override
    public Optional<DSolicitud> buscarPorId(Long id) {
        return dSolicitudRepository.findById(id);
    }

    public DSolicitud buscarId(Long id){
        return dSolicitudRepository.findById(id).get();
    }

    public DSolicitud crearSolicitud(DSolicitud unaSolicitud){
        return dSolicitudRepository.save(unaSolicitud);
    }

    public boolean eliminarSolicitud(Long id) {
        if (!dSolicitudRepository.existsById(id)) {
            return false;
        }

        dSolicitudRepository.deleteById(id);
        return true;
    }


    
}
