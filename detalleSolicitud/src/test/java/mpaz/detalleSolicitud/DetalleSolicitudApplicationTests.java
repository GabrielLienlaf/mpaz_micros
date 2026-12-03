package mpaz.detalleSolicitud;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import mpaz.detalleSolicitud.model.DSolicitud;
import mpaz.detalleSolicitud.repository.DSolicitudRepository;
import mpaz.detalleSolicitud.service.DSolicitudServicelmpl;

@ExtendWith(MockitoExtension.class)
class DSolicitudServiceTest {

    @Mock
    private DSolicitudRepository dSolicitudRepository;

    @InjectMocks
    private DSolicitudServicelmpl dSolicitudService;

    @Test
    void testObtenerTodos() {
        DSolicitud d = new DSolicitud(1L, 1L, 2L, "Incluir cable HDMI");
        when(dSolicitudRepository.findAll()).thenReturn(List.of(d));

        List<DSolicitud> resultado = dSolicitudService.obtenerTodos();

        assertEquals(1, resultado.size());
        assertEquals("Incluir cable HDMI", resultado.get(0).getComentarioDeSolicitud());
        verify(dSolicitudRepository).findAll();
    }

    @Test
    void testBuscarPorId() {
        DSolicitud d = new DSolicitud(1L, 1L, 2L, "Incluir cable HDMI");
        when(dSolicitudRepository.findById(1L)).thenReturn(Optional.of(d));

        Optional<DSolicitud> resultado = dSolicitudService.buscarPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals(2L, resultado.get().getEquipoId());
    }

    @Test
    void testCrearSolicitud() {
        DSolicitud d = new DSolicitud(1L, 1L, 2L, "Incluir cable HDMI");
        when(dSolicitudRepository.save(d)).thenReturn(d);

        DSolicitud creada = dSolicitudService.crearSolicitud(d);

        assertNotNull(creada);
        assertEquals(1L, creada.getSolicitudId());
        verify(dSolicitudRepository).save(d);
    }

    @Test
    void testEliminarSolicitudExistente() {
        when(dSolicitudRepository.existsById(1L)).thenReturn(true);

        boolean eliminada = dSolicitudService.eliminarSolicitud(1L);

        assertTrue(eliminada);
        verify(dSolicitudRepository).deleteById(1L);
    }

    @Test
    void testEliminarSolicitudNoExistente() {
        when(dSolicitudRepository.existsById(99L)).thenReturn(false);

        boolean eliminada = dSolicitudService.eliminarSolicitud(99L);

        assertFalse(eliminada);
        verify(dSolicitudRepository, never()).deleteById(99L);
    }
}
