package com.example.bankzy.service.usuario;

import com.example.bankzy.dto.usuario.response.BuscarDadosResumidosUsuarioResponse;

import java.util.UUID;

public interface UsuarioBuscarDadosService {

    BuscarDadosResumidosUsuarioResponse buscarDadosResumidosPorId(UUID usuarioId);

}
