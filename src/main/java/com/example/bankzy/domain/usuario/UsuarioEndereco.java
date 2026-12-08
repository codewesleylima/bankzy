package com.example.bankzy.domain.usuario;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class UsuarioEndereco {

    private String usuarioRua;
    private String usuarioCidade;
    private String usuarioCep;

    protected UsuarioEndereco() {}

}
