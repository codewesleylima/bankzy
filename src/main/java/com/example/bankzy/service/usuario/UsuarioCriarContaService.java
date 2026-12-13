package com.example.bankzy.service.usuario;

import com.example.bankzy.domain.usuario.Usuario;
import com.example.bankzy.dto.request.CriarUsuarioCompletoRequest;
import com.example.bankzy.dto.response.BuscarDadosResumidosUsuarioResponse;
import com.example.bankzy.dto.response.CriarUsuarioResponse;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UsuarioCriarContaService {

    BuscarDadosResumidosUsuarioResponse registrarNovoUsuarioCompleto(CriarUsuarioCompletoRequest criarUsuarioCompletoRequest);

}
