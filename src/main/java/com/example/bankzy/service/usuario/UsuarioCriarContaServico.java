package com.example.bankzy.service.usuario;

import com.example.bankzy.domain.usuario.Usuario;
import com.example.bankzy.dto.request.CriarUsuarioRequisicao;
import com.example.bankzy.dto.response.CriarUsuarioResposta;
import jakarta.transaction.Transactional;

public interface UsuarioCriarContaServico {
    @Transactional
    Usuario criarNovoUsuario(Usuario usuario);

    @Transactional
    CriarUsuarioResposta registrar(CriarUsuarioRequisicao criarUsuarioRequisicao);
}
