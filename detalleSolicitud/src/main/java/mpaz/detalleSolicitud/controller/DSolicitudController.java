package mpaz.detalleSolicitud.controller;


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

import mpaz.detalleSolicitud.model.DSolicitud;
import mpaz.detalleSolicitud.service.DSolicitudServicelmpl;



@RestController
@RequestMapping("/api/v1/detalle-solicitud")
public class DSolicitudController {

    @Autowired
    private DSolicitudServicelmpl dSolicitudService;

    @GetMapping
    public ResponseEntity<List<DSolicitud>> listar(){
        List<DSolicitud> dSolicitud = dSolicitudService.obtenerTodos();
        if (dSolicitud.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(dSolicitud);
    }

    @PostMapping
    public ResponseEntity<DSolicitud> guardarDetalleSolicitud(@RequestBody DSolicitud unaSolicitud){
        DSolicitud solicitudNueva = dSolicitudService.crearSolicitud(unaSolicitud);
        return ResponseEntity.status(HttpStatus.CREATED).body(solicitudNueva);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DSolicitud> buscarDetalleSolicitud(@PathVariable Long id){
        try{
            DSolicitud solicitud = dSolicitudService.buscarId(id);
            return ResponseEntity.ok(solicitud);
        }
        catch(Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<DSolicitud> modificar(@PathVariable Long id, @RequestBody DSolicitud unaSolicitud){
        try{
            DSolicitud solicitudExistente = dSolicitudService.buscarId(id);
            solicitudExistente.setComentarioDeSolicitud(unaSolicitud.getComentarioDeSolicitud());
            DSolicitud solicitudActualizada = dSolicitudService.crearSolicitud(solicitudExistente);
            return ResponseEntity.ok(solicitudActualizada);
        }
        catch(Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean eliminado = dSolicitudService.eliminarSolicitud(id);
        if (eliminado) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}