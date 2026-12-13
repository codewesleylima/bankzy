package com.example.bankzy.dto.usuario.request;

public record CriarUsuarioCompletoRequest(

        String nomeUsuario,
        UsuarioEnderecoRequest usuarioEndereco,
        UsuarioContatoRequest usuarioContato,
        UsuarioInfoProfissionalRequest usuarioInfoProfissional,
        UsuarioInfoPessoalRequest usuarioInfoPessoal
) {
}
