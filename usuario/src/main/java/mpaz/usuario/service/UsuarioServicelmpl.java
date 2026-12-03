package mpaz.usuario.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import mpaz.usuario.model.Usuario;
import mpaz.usuario.repository.UsuarioRepository;

@Service 
@Transactional
public class UsuarioServicelmpl implements UsuarioService {

  
    private final UsuarioRepository usuarioRepository ;

    public UsuarioServicelmpl(UsuarioRepository usuarioRepo) {
        this.usuarioRepository = usuarioRepo;
    }

    @Override
    public List<Usuario> obtenerTodos() {
        return usuarioRepository.findAll();
    }

    @Override
    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    public Usuario buscarId(Long id){
        return usuarioRepository.findById(id).get();
    }

    public List<Usuario> obtenerPerfil(){
        return usuarioRepository.findAll();
    }

    public Usuario crearUsuario(Usuario unUsuario){
        return usuarioRepository.save(unUsuario);
    }

    public boolean eliminarUsuario(Long id) {
        if (!usuarioRepository.existsById(id)) {
            return false;
        }

        usuarioRepository.deleteById(id);
        return true;
    }

    

}
