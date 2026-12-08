package com.example.bankzy.domain.usuario;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "bankzy_usuario")
@Getter
@Setter
@NoArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID usuarioId;
    private String nomeUsuario;
    private UsuarioEndereco usuarioEndereco;
    private UsuarioContato usuarioContato;
    private UsuarioInfoProfissional usuarioInfoProfissional;
    private UsuarioInfoPessoal usuarioInfoPessoal;

}
