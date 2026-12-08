package com.example.bankzy.domain.usuario;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class UsuarioContato {

    private String usuarioNumeroTelefone;
    private String usuarioEmail;

    protected UsuarioContato() {
    }

    public UsuarioContato(String usuarioNumeroTelefone, String usuarioEmail) {
        this.usuarioNumeroTelefone = usuarioNumeroTelefone;
        this.usuarioEmail = usuarioEmail;
    }
}
