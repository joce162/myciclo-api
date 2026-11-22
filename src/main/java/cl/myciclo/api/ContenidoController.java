package cl.myciclo.api;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api")
public class ContenidoController {

    private final ContenidoService servicio;

    public ContenidoController(ContenidoService servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/guias")
    public List<Guia> guias() {
        return servicio.listarGuias();
    }

    @GetMapping("/guias/{id}")
    public Guia guia(@PathVariable int id) {
        return servicio.buscarGuia(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Guía no encontrada"));
    }

    @GetMapping("/faqs")
    public List<Faq> faqs() {
        return servicio.listarFaqs();
    }
}
