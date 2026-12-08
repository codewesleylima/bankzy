package com.example.bankzy.dto.request;

public record CriarUsuarioRequisicao(
        String nomeCompleto,
        String cpf,
        String dataNascimento,
        String email,
        String senha
) {
}
