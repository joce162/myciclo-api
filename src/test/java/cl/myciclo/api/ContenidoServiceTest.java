package cl.myciclo.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContenidoServiceTest {

    private final ContenidoService servicio = new ContenidoService();

    @Test
    void listaDeGuiasNoEstaVacia() {
        assertFalse(servicio.listarGuias().isEmpty());
    }

    @Test
    void buscaGuiaExistentePorId() {
        assertEquals("¿Qué es EVA?", servicio.buscarGuia(1).orElseThrow().titulo());
    }

    @Test
    void guiaInexistenteDevuelveVacio() {
        assertTrue(servicio.buscarGuia(999).isEmpty());
    }

    @Test
    void listaDeFaqsNoEstaVacia() {
        assertFalse(servicio.listarFaqs().isEmpty());
    }
}
