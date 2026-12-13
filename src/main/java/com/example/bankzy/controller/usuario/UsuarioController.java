package com.example.bankzy.controller.usuario;

import com.example.bankzy.domain.usuario.Usuario;
import com.example.bankzy.dto.request.CriarUsuarioCompletoRequest;
import com.example.bankzy.dto.response.BuscarDadosResumidosUsuarioResponse;
import com.example.bankzy.dto.response.CriarUsuarioResponse;
import com.example.bankzy.service.usuario.UsuarioBuscarDadosService;
import com.example.bankzy.service.usuario.UsuarioCriarContaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

    private final UsuarioCriarContaService usuarioCriarContaService;
    private final UsuarioBuscarDadosService usuarioBuscarDadosService;

    public UsuarioController(UsuarioCriarContaService usuarioCriarContaService, UsuarioBuscarDadosService usuarioBuscarDadosService) {
        this.usuarioCriarContaService = usuarioCriarContaService;
        this.usuarioBuscarDadosService = usuarioBuscarDadosService;
    }

    @PostMapping("/registrar")
    public BuscarDadosResumidosUsuarioResponse registrar(@RequestBody CriarUsuarioCompletoRequest criarUsuarioCompletoRequest) {
        return usuarioCriarContaService.registrarNovoUsuarioCompleto(criarUsuarioCompletoRequest);
    }

    @GetMapping("/buscar/{usuarioId}")
    public BuscarDadosResumidosUsuarioResponse buscarDadosResumidosPorId(@PathVariable UUID usuarioId){
        return usuarioBuscarDadosService.buscarDadosResumidosPorId(usuarioId);
    }
}
