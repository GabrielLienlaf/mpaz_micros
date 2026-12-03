package mpaz.categoriaE.service;

import java.util.List;
import java.util.Optional;

import mpaz.categoriaE.model.CategoriaE;


public interface CategoriaEService {
    
    List<CategoriaE> obtenerTodas();
    Optional<CategoriaE> buscarPorId(Long id);
    CategoriaE crearCategoria(CategoriaE unaCategoria);

}
