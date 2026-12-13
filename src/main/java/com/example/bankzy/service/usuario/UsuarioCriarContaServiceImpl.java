package com.example.bankzy.service.usuario;

import com.example.bankzy.domain.usuario.*;
import com.example.bankzy.dto.usuario.request.CriarUsuarioCompletoRequest;
import com.example.bankzy.dto.usuario.response.BuscarDadosResumidosUsuarioResponse;
import com.example.bankzy.mapper.usuario.UsuarioMapper;
import com.example.bankzy.repository.usuario.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioCriarContaServiceImpl implements UsuarioCriarContaService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    public UsuarioCriarContaServiceImpl(UsuarioRepository usuarioRepository, UsuarioMapper usuarioMapper) {
        this.usuarioRepository = usuarioRepository;
        this.usuarioMapper = usuarioMapper;
    }

    @Override
    public BuscarDadosResumidosUsuarioResponse registrarNovoUsuarioCompleto(CriarUsuarioCompletoRequest criarUsuarioCompletoRequest)  {

        Usuario usuario = usuarioMapper.toUsuario(criarUsuarioCompletoRequest);
        Usuario usuarioSalvo = usuarioRepository.save(usuario);

        return usuarioMapper.toResumo(usuarioSalvo);

    }

}

