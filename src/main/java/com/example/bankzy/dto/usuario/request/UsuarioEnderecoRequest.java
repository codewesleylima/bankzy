package com.example.bankzy.dto.usuario.request;

public record UsuarioEnderecoRequest (

        String usuarioRua,
        String usuarioCidade,
        String usuarioCep
){
}
