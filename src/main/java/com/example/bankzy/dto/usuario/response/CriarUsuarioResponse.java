package com.example.bankzy.dto.usuario.response;

import com.example.bankzy.domain.usuario.Usuario;

public record CriarUsuarioResponse(
        String id,
        String nomeCompleto,
        String cpf,
        String email
) {

    public static CriarUsuarioResponse doModelo(Usuario usuario) {
        return new CriarUsuarioResponse(
                usuario.getUsuarioId().toString(),
                usuario.getNomeUsuario(),
                usuario.getUsuarioInfoPessoal().getUsuarioCpf(),
                usuario.getUsuarioContato().getUsuarioEmail()
        );
    }
}
