package mpaz.categoriaE;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import mpaz.categoriaE.model.CategoriaE;
import mpaz.categoriaE.repository.CategoriaERepository;
import mpaz.categoriaE.service.CategoriaEServicelmpl;

@ExtendWith(MockitoExtension.class)
class CategoriaEServiceTest {

    @Mock
    private CategoriaERepository categoriaERepository;

    @InjectMocks
    private CategoriaEServicelmpl categoriaEService;

    @Test
    void testObtenerTodas() {
        CategoriaE c = new CategoriaE(1L, "Proyectores", "Equipos audiovisuales");
        when(categoriaERepository.findAll()).thenReturn(List.of(c));

        List<CategoriaE> resultado = categoriaEService.obtenerTodas();

        assertEquals(1, resultado.size());
        assertEquals("Proyectores", resultado.get(0).getNombre());
        verify(categoriaERepository).findAll();
    }

    @Test
    void testBuscarPorId() {
        CategoriaE c = new CategoriaE(1L, "Proyectores", "Equipos audiovisuales");
        when(categoriaERepository.findById(1L)).thenReturn(Optional.of(c));

        Optional<CategoriaE> resultado = categoriaEService.buscarPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Equipos audiovisuales", resultado.get().getDescripcion());
    }

    @Test
    void testCrearCategoria() {
        CategoriaE c = new CategoriaE(1L, "Proyectores", "Equipos audiovisuales");
        when(categoriaERepository.save(c)).thenReturn(c);

        CategoriaE creada = categoriaEService.crearCategoria(c);

        assertNotNull(creada);
        assertEquals("Proyectores", creada.getNombre());
        verify(categoriaERepository).save(c);
    }

    @Test
    void testEliminarCategoriaExistente() {
        when(categoriaERepository.existsById(1L)).thenReturn(true);

        boolean eliminada = categoriaEService.eliminarCategoria(1L);

        assertTrue(eliminada);
        verify(categoriaERepository).deleteById(1L);
    }

    @Test
    void testEliminarCategoriaNoExistente() {
        when(categoriaERepository.existsById(99L)).thenReturn(false);

        boolean eliminada = categoriaEService.eliminarCategoria(99L);

        assertFalse(eliminada);
        verify(categoriaERepository, never()).deleteById(99L);
    }
}
