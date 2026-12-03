package mpaz.equipo;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import mpaz.equipo.model.Equipo;
import mpaz.equipo.repository.EquipoRepository;
import mpaz.equipo.service.EquipoServicelmpl;

@ExtendWith(MockitoExtension.class)
class EquipoServiceTest {

    @Mock
    private EquipoRepository equipoRepository;

    @InjectMocks
    private EquipoServicelmpl equipoService;

    @Test
    void testObtenerTodas() {
        Equipo e = new Equipo(1L, "Proyector Epson", 1L, "Epson", "X49", 5, "DISPONIBLE");
        when(equipoRepository.findAll()).thenReturn(List.of(e));

        List<Equipo> resultado = equipoService.obtenerTodas();

        assertEquals(1, resultado.size());
        assertEquals("Proyector Epson", resultado.get(0).getNombre());
        verify(equipoRepository).findAll();
    }

    @Test
    void testBuscarPorId() {
        Equipo e = new Equipo(1L, "Proyector Epson", 1L, "Epson", "X49", 5, "DISPONIBLE");
        when(equipoRepository.findById(1L)).thenReturn(Optional.of(e));

        Optional<Equipo> resultado = equipoService.buscarPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Epson", resultado.get().getMarca());
    }

    @Test
    void testCrearEquipo() {
        Equipo e = new Equipo(1L, "Proyector Epson", 1L, "Epson", "X49", 5, "DISPONIBLE");
        when(equipoRepository.save(e)).thenReturn(e);

        Equipo creado = equipoService.crearEquipo(e);

        assertNotNull(creado);
        assertEquals(5, creado.getStockTotal());
        verify(equipoRepository).save(e);
    }

    @Test
    void testEliminarEquipoExistente() {
        when(equipoRepository.existsById(1L)).thenReturn(true);

        boolean eliminado = equipoService.eliminarEquipo(1L);

        assertTrue(eliminado);
        verify(equipoRepository).deleteById(1L);
    }

    @Test
    void testEliminarEquipoNoExistente() {
        when(equipoRepository.existsById(99L)).thenReturn(false);

        boolean eliminado = equipoService.eliminarEquipo(99L);

        assertFalse(eliminado);
        verify(equipoRepository, never()).deleteById(99L);
    }
}
