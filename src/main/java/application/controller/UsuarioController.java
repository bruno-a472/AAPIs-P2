package application.controller;

import application.model.Usuario;
import application.repository.UsuarioRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@Tag(name = "Usuários", description = "Gerenciamento de usuários")
public class UsuarioController {

    @Autowired
    private UsuarioRepository repoUsuario;

    @Autowired
    private PasswordEncoder pwdEncoder;

    @Operation(summary = "Registrar um usuário")
    @PostMapping
    public Usuario register(@RequestBody Usuario usuario) {
        String encoded = pwdEncoder.encode(usuario.getPassword());
        usuario.setPassword(encoded);
        return repoUsuario.save(usuario);
    }

    @Operation(summary = "Obter todos os usuários")
    @GetMapping
    public List<Usuario> listAll() {
        return repoUsuario.findAll();
    }
}