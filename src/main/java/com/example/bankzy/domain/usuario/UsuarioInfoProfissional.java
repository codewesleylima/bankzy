package com.example.bankzy.domain.usuario;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Embeddable
@Getter
@Setter
public class UsuarioInfoProfissional {

    private String infoProOcupacao;
    private TipoEmprego infoProTipoEmprego;
    private String infoProNomeEmpresa;
    private String infoProCnpjEmpresa;
    private BigDecimal infoProRenda;
    private LocalDate infoProDataAdmissao;

    protected UsuarioInfoProfissional() {}

}
