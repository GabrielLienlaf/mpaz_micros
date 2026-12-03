package mpaz.usuario.controller;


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

import mpaz.usuario.model.Usuario;
import mpaz.usuario.service.UsuarioServicelmpl;



@RestController
@RequestMapping("/api/v1/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioServicelmpl usuarioService;

    @GetMapping
    public ResponseEntity<List<Usuario>> listar(){
        List<Usuario> usuario = usuarioService.obtenerTodos();
        if (usuario.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(usuario);

    }

    @PostMapping
    public ResponseEntity<Usuario> guardarUsuario(@RequestBody Usuario unUsuario){
        Usuario usuarioNuevo = usuarioService.crearUsuario(unUsuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioNuevo);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscarUsuario(@PathVariable Long id){
        try{
            Usuario usuario = usuarioService.buscarId(id);
            return ResponseEntity.ok(usuario);
        }
        catch(Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Usuario> modificar(@PathVariable Long id, @RequestBody Usuario unUsuario){
        try{
            Usuario usuarioExistente = usuarioService.buscarId(id);
            usuarioExistente.setRut(unUsuario.getRut());
            usuarioExistente.setNombre(unUsuario.getNombre());
            usuarioExistente.setApellido(unUsuario.getApellido());
            usuarioExistente.setCorreo(unUsuario.getCorreo());
            usuarioExistente.setCargo(unUsuario.getCargo());
            usuarioExistente.setRol(unUsuario.getRol());
            Usuario usuarioActualizado = usuarioService.crearUsuario(usuarioExistente);
            return ResponseEntity.ok(usuarioActualizado);
        }
        catch(Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarUsuario(@PathVariable Long id) {
        boolean eliminado = usuarioService.eliminarUsuario(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Usuario eliminado correctamente");
    }
    
}
