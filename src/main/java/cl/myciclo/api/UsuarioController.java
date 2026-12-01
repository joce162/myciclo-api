package cl.myciclo.api;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/**
 * CRUD de usuarios. Guarda email y contraseña (como hash BCrypt) en la base de datos H2.
 * El diario y el calendario de la usuaria NO pasan por aquí: siguen solo en el teléfono.
 */
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    public record Credenciales(String email, String password) {
    }

    public record UsuarioDto(Long id, String email) {
    }

    private final UsuarioRepository repositorio;
    private final PasswordEncoder encoder = new BCryptPasswordEncoder();

    public UsuarioController(UsuarioRepository repositorio) {
        this.repositorio = repositorio;
    }

    // CREATE: registrar usuario
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioDto registrar(@RequestBody Credenciales c) {
        String email = validarEmail(c);
        validarPassword(c);
        if (repositorio.existsByEmail(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El usuario ya existe");
        }
        Usuario guardado = repositorio.save(new Usuario(email, encoder.encode(c.password())));
        return aDto(guardado);
    }

    // READ: iniciar sesión (verifica email y contraseña)
    @PostMapping("/login")
    public UsuarioDto login(@RequestBody Credenciales c) {
        String email = normalizar(c == null ? null : c.email());
        String password = (c == null || c.password() == null) ? "" : c.password();
        Usuario usuario = repositorio.findByEmail(email)
            .filter(u -> encoder.matches(password, u.getPasswordHash()))
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales incorrectas"));
        return aDto(usuario);
    }

    // READ: listar usuarios (sin contraseñas)
    @GetMapping
    public List<UsuarioDto> listar() {
        return repositorio.findAll().stream().map(UsuarioController::aDto).toList();
    }

    // READ: un usuario
    @GetMapping("/{id}")
    public UsuarioDto obtener(@PathVariable Long id) {
        return aDto(buscar(id));
    }

    // UPDATE: cambiar email y/o contraseña
    @PutMapping("/{id}")
    public UsuarioDto actualizar(@PathVariable Long id, @RequestBody Credenciales c) {
        Usuario usuario = buscar(id);
        if (c != null && c.email() != null && !c.email().isBlank()) {
            String nuevoEmail = validarEmail(c);
            if (!nuevoEmail.equals(usuario.getEmail()) && repositorio.existsByEmail(nuevoEmail)) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "El email ya está en uso");
            }
            usuario.setEmail(nuevoEmail);
        }
        if (c != null && c.password() != null && !c.password().isBlank()) {
            validarPassword(c);
            usuario.setPasswordHash(encoder.encode(c.password()));
        }
        return aDto(repositorio.save(usuario));
    }

    // DELETE: eliminar usuario
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        if (!repositorio.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado");
        }
        repositorio.deleteById(id);
    }

    private Usuario buscar(Long id) {
        return repositorio.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
    }

    private static String normalizar(String email) {
        return email == null ? "" : email.trim().toLowerCase();
    }

    private static String validarEmail(Credenciales c) {
        String email = normalizar(c == null ? null : c.email());
        if (email.isEmpty() || !email.contains("@")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email inválido");
        }
        return email;
    }

    private static void validarPassword(Credenciales c) {
        if (c == null || c.password() == null || c.password().length() < 6) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La contraseña debe tener al menos 6 caracteres");
        }
    }

    private static UsuarioDto aDto(Usuario u) {
        return new UsuarioDto(u.getId(), u.getEmail());
    }
}
