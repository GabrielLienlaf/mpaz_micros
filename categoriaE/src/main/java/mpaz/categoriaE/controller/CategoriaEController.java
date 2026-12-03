package mpaz.categoriaE.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mpaz.categoriaE.model.CategoriaE;
import mpaz.categoriaE.service.CategoriaEServicelmpl;


@RestController
@RequestMapping("/api/v1/categoria")
public class CategoriaEController {

    @Autowired 
    private CategoriaEServicelmpl categoriaEService;

    @GetMapping
    public ResponseEntity<List<CategoriaE>> listar(){
        List<CategoriaE> categoria = categoriaEService.obtenerTodas();
        if (categoria.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(categoria);

    }

    @PostMapping
    public ResponseEntity<CategoriaE> guardarCategoria(@RequestBody CategoriaE unaCategoria){
        CategoriaE categoriaNueva = categoriaEService.crearCategoria(unaCategoria);
        return ResponseEntity.status(HttpStatus.CREATED).body(categoriaNueva);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaE> buscarCategoria(@PathVariable Long id){
        try{
            CategoriaE categoria = categoriaEService.buscarId(id);
            return ResponseEntity.ok(categoria);
        }
        catch(Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaE> modificar(@PathVariable Long id, @RequestBody CategoriaE unaCategoria){
        try{
            CategoriaE categoriaExistente = categoriaEService.buscarId(id);
            categoriaExistente.setNombre(unaCategoria.getNombre());
            categoriaExistente.setDescripcion(unaCategoria.getDescripcion());
            CategoriaE categoriaActualizada = categoriaEService.crearCategoria(categoriaExistente);
            return ResponseEntity.ok(categoriaActualizada);
        }
        catch(Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        try{
            categoriaEService.eliminarCategoria(id);
            return ResponseEntity.noContent().build();
        }
        catch(Exception e){
            return ResponseEntity.notFound().build();
        }
    }
    
}
