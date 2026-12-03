package mpaz.solicitudTicket.controller;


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

import mpaz.solicitudTicket.model.Solicitud;
import mpaz.solicitudTicket.service.SolicitudServicelmpl;



@RestController
@RequestMapping("/api/v1/solicitud")
public class SolicitudController {

    @Autowired
    private SolicitudServicelmpl solicitudService;

    @GetMapping
    public ResponseEntity<List<Solicitud>> listar(){
        List<Solicitud> solicitud = solicitudService.obtenerTodas();
        if (solicitud.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(solicitud);
    }

    @PostMapping
    public ResponseEntity<Solicitud> guardarSolicitud(@RequestBody Solicitud unaSolicitud){
        Solicitud solicitudNueva = solicitudService.crearSolicitud(unaSolicitud);
        return ResponseEntity.status(HttpStatus.CREATED).body(solicitudNueva);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Solicitud> buscarSolicitud(@PathVariable Long id){
        try{
            Solicitud solicitud = solicitudService.buscarId(id);
            return ResponseEntity.ok(solicitud);
        }
        catch(Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Solicitud> modificar(@PathVariable Long id, @RequestBody Solicitud unaSolicitud){
        try{
            Solicitud solicitudExistente = solicitudService.buscarId(id);
            solicitudExistente.setSalaUtilizacion(unaSolicitud.getSalaUtilizacion());
            solicitudExistente.setFechaPlanificada(unaSolicitud.getFechaPlanificada());
            solicitudExistente.setEstadoTicket(unaSolicitud.getEstadoTicket());
            solicitudExistente.setFechaCreacion(unaSolicitud.getFechaCreacion());
            solicitudExistente.setComentario_gestion(unaSolicitud.getComentario_gestion());
            Solicitud solicitudActualizada = solicitudService.crearSolicitud(solicitudExistente);
            return ResponseEntity.ok(solicitudActualizada);
        }
        catch(Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean eliminado = solicitudService.eliminarSolicitud(id);
        if (eliminado) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
}
