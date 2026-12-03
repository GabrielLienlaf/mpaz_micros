package mpaz.usuario.service;

import java.util.List;
import java.util.Optional;

import mpaz.usuario.model.Usuario;


public interface UsuarioService {  

    List<Usuario> obtenerTodos();
    Optional<Usuario> buscarPorId(Long id);
    Usuario crearUsuario(Usuario unUsuario);

}