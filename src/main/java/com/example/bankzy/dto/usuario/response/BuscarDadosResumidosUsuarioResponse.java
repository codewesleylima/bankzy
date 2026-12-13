package com.example.bankzy.dto.usuario.response;

import com.example.bankzy.domain.usuario.Usuario;

public record BuscarDadosResumidosUsuarioResponse (

        String usuarioId,
        String nomeUsuario,
        String usuarioEmail,
        String usuarioNumeroTelefone
){

    public static BuscarDadosResumidosUsuarioResponse doModelo(Usuario usuario) {
        return new BuscarDadosResumidosUsuarioResponse(
                usuario.getUsuarioId().toString(),
                usuario.getNomeUsuario(),
                usuario.getUsuarioContato().getUsuarioEmail(),
                usuario.getUsuarioContato().getUsuarioNumeroTelefone()
        );
    }
}
