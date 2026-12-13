package com.example.bankzy.service.usuario;

import com.example.bankzy.domain.usuario.Usuario;
import com.example.bankzy.dto.response.BuscarDadosResumidosUsuarioResponse;
import com.example.bankzy.mapper.UsuarioMapper;
import com.example.bankzy.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
public class UsuarioBuscarDadosServiceImpl implements UsuarioBuscarDadosService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    public UsuarioBuscarDadosServiceImpl(UsuarioRepository usuarioRepository, UsuarioMapper usuarioMapper) {
        this.usuarioRepository = usuarioRepository;
        this.usuarioMapper = usuarioMapper;
    }

    @Override
    public BuscarDadosResumidosUsuarioResponse buscarDadosResumidosPorId(UUID usuarioId) {

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado"));
        return usuarioMapper.toResumo(usuario);
    }

}
