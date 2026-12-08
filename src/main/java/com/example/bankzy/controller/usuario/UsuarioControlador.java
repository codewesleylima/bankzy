package com.example.bankzy.controller.usuario;

import com.example.bankzy.domain.usuario.Usuario;
import com.example.bankzy.dto.request.CriarUsuarioRequisicao;
import com.example.bankzy.dto.response.CriarUsuarioResposta;
import com.example.bankzy.service.usuario.UsuarioCriarContaServico;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("usuario")
public class UsuarioControlador {

    private final UsuarioCriarContaServico usuarioCriarContaServico;

    public UsuarioControlador(UsuarioCriarContaServico usuarioCriarContaServico) {
        this.usuarioCriarContaServico = usuarioCriarContaServico;
    }

    @PostMapping("/criar")
    public Usuario criarNovoUsuario(@RequestBody Usuario usuario) {
        return usuarioCriarContaServico.criarNovoUsuario(usuario);
    }

    @PostMapping("/registrar")
    public CriarUsuarioResposta registrar(@RequestBody CriarUsuarioRequisicao criarUsuarioRequisicao) {
        return usuarioCriarContaServico.registrar(criarUsuarioRequisicao);
    }
}
