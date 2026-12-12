package com.example.bankzy.controller.usuario;

import com.example.bankzy.domain.usuario.Usuario;
import com.example.bankzy.dto.request.CriarUsuarioRequest;
import com.example.bankzy.dto.response.CriarUsuarioResponse;
import com.example.bankzy.service.usuario.UsuarioCriarContaService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("usuario")
public class UsuarioController {

    private final UsuarioCriarContaService usuarioCriarContaService;

    public UsuarioController(UsuarioCriarContaService usuarioCriarContaService) {
        this.usuarioCriarContaService = usuarioCriarContaService;
    }

    @PostMapping("/criar")
    public Usuario criarNovoUsuario(@RequestBody Usuario usuario) {
        return usuarioCriarContaService.criarNovoUsuario(usuario);
    }

    @PostMapping("/registrar")
    public CriarUsuarioResponse registrar(@RequestBody CriarUsuarioRequest criarUsuarioRequest) {
        return usuarioCriarContaService.registrar(criarUsuarioRequest);
    }
}
