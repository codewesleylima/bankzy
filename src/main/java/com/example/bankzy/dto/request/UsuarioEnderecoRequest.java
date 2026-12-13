package com.example.bankzy.dto.request;

public record UsuarioEnderecoRequest (

        String usuarioRua,
        String usuarioCidade,
        String usuarioCep
){
}
