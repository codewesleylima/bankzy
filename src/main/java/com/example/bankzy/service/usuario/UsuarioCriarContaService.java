package com.example.bankzy.service.usuario;

import com.example.bankzy.dto.usuario.request.CriarUsuarioCompletoRequest;
import com.example.bankzy.dto.usuario.response.BuscarDadosResumidosUsuarioResponse;

public interface UsuarioCriarContaService {

    BuscarDadosResumidosUsuarioResponse registrarNovoUsuarioCompleto(CriarUsuarioCompletoRequest criarUsuarioCompletoRequest);

}
