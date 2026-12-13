package com.example.bankzy.dto.request;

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
