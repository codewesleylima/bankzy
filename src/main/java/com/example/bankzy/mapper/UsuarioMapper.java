package com.example.bankzy.mapper;

import com.example.bankzy.domain.usuario.*;
import com.example.bankzy.dto.request.*;
import com.example.bankzy.dto.response.BuscarDadosResumidosUsuarioResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    @Mapping(target = "usuarioId", ignore = true)
    Usuario toUsuario(CriarUsuarioCompletoRequest criarUsuarioCompletoRequest);

    @Mapping(source = "usuarioContato.usuarioEmail", target = "usuarioEmail")
    @Mapping(source = "usuarioContato.usuarioNumeroTelefone", target = "usuarioNumeroTelefone")
    BuscarDadosResumidosUsuarioResponse toResumo(Usuario usuario);
}
