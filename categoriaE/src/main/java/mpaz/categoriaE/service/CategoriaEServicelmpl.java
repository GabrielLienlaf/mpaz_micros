package mpaz.categoriaE.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import mpaz.categoriaE.model.CategoriaE;
import mpaz.categoriaE.repository.CategoriaERepository;

@Service
@Transactional 
public class CategoriaEServicelmpl implements CategoriaEService {

    private final CategoriaERepository categoriaERepository ;

    public CategoriaEServicelmpl(CategoriaERepository categoriaERepo) {
        this.categoriaERepository = categoriaERepo;
    }

    public List<CategoriaE> obtenerTodas() {
        return categoriaERepository.findAll();
    }
    
    public Optional<CategoriaE> buscarPorId(Long id) {
        return categoriaERepository.findById(id);
    }
    public CategoriaE buscarId(Long id){
        return categoriaERepository.findById(id).get();
    }

    public CategoriaE crearCategoria(CategoriaE unaCategoria){
        return categoriaERepository.save(unaCategoria);
    }

    public boolean eliminarCategoria(Long id) {
        if (!categoriaERepository.existsById(id)) {
            return false;
        }

        categoriaERepository.deleteById(id);
        return true;
    }

}
    