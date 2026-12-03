package mpaz.solicitudTicket;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import mpaz.solicitudTicket.model.Solicitud;
import mpaz.solicitudTicket.repository.SolicitudRepository;
import mpaz.solicitudTicket.service.SolicitudServicelmpl;

@ExtendWith(MockitoExtension.class)
class SolicitudServiceTest {

    @Mock
    private SolicitudRepository solicitudRepository;

    @InjectMocks
    private SolicitudServicelmpl solicitudService;

    @Test
    void testObtenerTodas() {
        Solicitud s = new Solicitud(1L, 1L, "Sala 101", "2026-12-10", "PENDIENTE", "2026-12-03", "Sin comentarios");
        when(solicitudRepository.findAll()).thenReturn(List.of(s));

        List<Solicitud> resultado = solicitudService.obtenerTodas();

        assertEquals(1, resultado.size());
        assertEquals("Sala 101", resultado.get(0).getSalaUtilizacion());
        verify(solicitudRepository).findAll();
    }

    @Test
    void testBuscarPorId() {
        Solicitud s = new Solicitud(1L, 1L, "Sala 101", "2026-12-10", "PENDIENTE", "2026-12-03", "Sin comentarios");
        when(solicitudRepository.findById(1L)).thenReturn(Optional.of(s));

        Optional<Solicitud> resultado = solicitudService.buscarPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("PENDIENTE", resultado.get().getEstadoTicket());
    }

    @Test
    void testCrearSolicitud() {
        Solicitud s = new Solicitud(1L, 1L, "Sala 101", "2026-12-10", "PENDIENTE", "2026-12-03", "Sin comentarios");
        when(solicitudRepository.save(s)).thenReturn(s);

        Solicitud creada = solicitudService.crearSolicitud(s);

        assertNotNull(creada);
        assertEquals(1L, creada.getUsuarioId());
        verify(solicitudRepository).save(s);
    }

    @Test
    void testEliminarSolicitudExistente() {
        when(solicitudRepository.existsById(1L)).thenReturn(true);

        boolean eliminada = solicitudService.eliminarSolicitud(1L);

        assertTrue(eliminada);
        verify(solicitudRepository).deleteById(1L);
    }

    @Test
    void testEliminarSolicitudNoExistente() {
        when(solicitudRepository.existsById(99L)).thenReturn(false);

        boolean eliminada = solicitudService.eliminarSolicitud(99L);

        assertFalse(eliminada);
        verify(solicitudRepository, never()).deleteById(99L);
    }
}
