package mpaz.usuario;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import mpaz.usuario.model.Usuario;
import mpaz.usuario.repository.UsuarioRepository;
import mpaz.usuario.service.UsuarioServicelmpl;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioServicelmpl usuarioService;

    @Test
    void testObtenerTodos() {
        Usuario u = new Usuario(1L, "12345678-9", "Juan", "Perez", "juan@mpaz.cl", "Docente", "SOLICITANTE");
        when(usuarioRepository.findAll()).thenReturn(List.of(u));

        List<Usuario> resultado = usuarioService.obtenerTodos();

        assertEquals(1, resultado.size());
        assertEquals("Juan", resultado.get(0).getNombre());
        verify(usuarioRepository).findAll();
    }

    @Test
    void testBuscarPorId() {
        Usuario u = new Usuario(1L, "12345678-9", "Juan", "Perez", "juan@mpaz.cl", "Docente", "SOLICITANTE");
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(u));

        Optional<Usuario> resultado = usuarioService.buscarPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("12345678-9", resultado.get().getRut());
    }

    @Test
    void testCrearUsuario() {
        Usuario u = new Usuario(1L, "12345678-9", "Juan", "Perez", "juan@mpaz.cl", "Docente", "SOLICITANTE");
        when(usuarioRepository.save(u)).thenReturn(u);

        Usuario creado = usuarioService.crearUsuario(u);

        assertNotNull(creado);
        assertEquals("Perez", creado.getApellido());
        verify(usuarioRepository).save(u);
    }

    @Test
    void testEliminarUsuarioExistente() {
        when(usuarioRepository.existsById(1L)).thenReturn(true);

        boolean eliminado = usuarioService.eliminarUsuario(1L);


         assertTrue(eliminado);
        verify(usuarioRepository).deleteById(1L);
    }
}