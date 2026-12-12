package com.example.bankzy.dto.request;

public record CriarUsuarioRequest(
        String nomeCompleto,
        String cpf,
        String dataNascimento,
        String email,
        String senha
) {
}
