package mpaz.equipo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import mpaz.equipo.model.Equipo;
import mpaz.equipo.repository.EquipoRepository;

@Service
@Transactional
public class EquipoServicelmpl implements EquipoService {

    private final EquipoRepository equipoRepository ;

    public EquipoServicelmpl(EquipoRepository equipoRepo) {
        this.equipoRepository = equipoRepo;
    }

    @Override
    public List<Equipo> obtenerTodas() {
        return equipoRepository.findAll();
    }
    
    @Override
    public Optional<Equipo> buscarPorId(Long id) {
        return equipoRepository.findById(id);
    }

    public Equipo buscarId(Long id){
        return equipoRepository.findById(id).get();
    }

    public Equipo crearEquipo(Equipo unEquipo){
        return equipoRepository.save(unEquipo);
    }

    public boolean eliminarEquipo(Long id) {
        if (!equipoRepository.existsById(id)) {
            return false;
        }

        equipoRepository.deleteById(id);
        return true;
    }


    
}