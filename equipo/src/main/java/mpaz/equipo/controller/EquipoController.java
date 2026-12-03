package mpaz.equipo.controller;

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

import mpaz.equipo.model.Equipo;
import mpaz.equipo.service.EquipoServicelmpl;




@RestController
@RequestMapping("/api/v1/equipo")
public class EquipoController {

    @Autowired
    private EquipoServicelmpl equipoService;

    @GetMapping
    public ResponseEntity<List<Equipo>> listar() {
        List<Equipo> equipo = equipoService.obtenerTodas();
        if (equipo.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(equipo);
    }

    @PostMapping
    public ResponseEntity<Equipo> guardarEquipo(@RequestBody Equipo unEquipo) {
        Equipo equipoNuevo = equipoService.crearEquipo(unEquipo);
        return ResponseEntity.status(HttpStatus.CREATED).body(equipoNuevo);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Equipo> buscarEquipo(@PathVariable Long id) {
        try {
            Equipo equipo = equipoService.buscarId(id);
            return ResponseEntity.ok(equipo);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Equipo> modificar(@PathVariable Long id, @RequestBody Equipo unEquipo) {
        try {
            Equipo equipoExistente = equipoService.buscarId(id);
            equipoExistente.setNombre(unEquipo.getNombre());
            equipoExistente.setMarca(unEquipo.getMarca());
            equipoExistente.setModelo(unEquipo.getModelo());
            equipoExistente.setStockTotal(unEquipo.getStockTotal());
            equipoExistente.setEstado(unEquipo.getEstado());
            Equipo equipoActualizado = equipoService.crearEquipo(equipoExistente);
            return ResponseEntity.ok(equipoActualizado);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEquipo(@PathVariable Long id) {
        try {
            boolean eliminado = equipoService.eliminarEquipo(id);
            if (eliminado) {
                return ResponseEntity.noContent().build();
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
}
