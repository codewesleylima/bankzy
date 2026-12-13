package com.example.bankzy.dto.usuario.request;

import java.time.LocalDate;

public record UsuarioInfoPessoalRequest (
        String usuarioCpf,
        String usuarioRg,
        LocalDate usuarioDataNascimento,
        String usuarioNomeMae,
        String usuarioNacionalidade,
        GeneroRequest usuarioGenero,
        String cpfTutorLegal
) {
}
