package com.example.bankzy.domain.usuario;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.Period;

@Embeddable
@Getter
@Setter
public class UsuarioInfoPessoal {

    private static final int IDADE_MINIMA = 12;
    private static final int IDADE_MAIORIDADE = 18;

    private String usuarioCpf;
    private String usuarioRg;
    private LocalDate usuarioDataNascimento;
    private String usuarioNomeMae;
    private String usuarioNacionalidade;
    private Genero usuarioGenero;
    private String cpfTutorLegal;

    public UsuarioInfoPessoal() {}

    public boolean atendeIdadeMinima() {
        if (usuarioDataNascimento == null) return false;
        return Period.between(usuarioDataNascimento, LocalDate.now()).getYears() >= IDADE_MINIMA;
    }

    public boolean ehMenor() {
        if (usuarioDataNascimento == null) return false;
        int idade = Period.between(usuarioDataNascimento, LocalDate.now()).getYears();
        return idade >= IDADE_MINIMA && idade < IDADE_MAIORIDADE;
    }

}
