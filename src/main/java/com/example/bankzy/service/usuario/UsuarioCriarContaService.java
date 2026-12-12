package com.example.bankzy.service.usuario;

import com.example.bankzy.domain.usuario.Usuario;
import com.example.bankzy.dto.request.CriarUsuarioRequest;
import com.example.bankzy.dto.response.CriarUsuarioResponse;
import jakarta.transaction.Transactional;

public interface UsuarioCriarContaService {
    @Transactional
    Usuario criarNovoUsuario(Usuario usuario);

    @Transactional
    CriarUsuarioResponse registrar(CriarUsuarioRequest criarUsuarioRequest);
}
