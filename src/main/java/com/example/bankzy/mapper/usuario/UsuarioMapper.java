package com.example.bankzy.mapper.usuario;

import com.example.bankzy.domain.usuario.*;
import com.example.bankzy.dto.usuario.request.CriarUsuarioCompletoRequest;
import com.example.bankzy.dto.usuario.response.BuscarDadosResumidosUsuarioResponse;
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
