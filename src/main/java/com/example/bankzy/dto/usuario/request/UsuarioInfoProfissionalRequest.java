package com.example.bankzy.dto.usuario.request;

import java.math.BigDecimal;
import java.time.LocalDate;

public record UsuarioInfoProfissionalRequest (
        String infoProOcupacao,
        TipoEmpregoRequest infoProTipoEmprego,
        String infoProNomeEmpresa,
        String infoProCnpjEmpresa,
        BigDecimal infoProRenda,
        LocalDate infoProDataAdmissao

){
}
