package com.example.bankzy.service.usuario;

import com.example.bankzy.domain.usuario.Usuario;
import com.example.bankzy.domain.usuario.UsuarioContato;
import com.example.bankzy.domain.usuario.UsuarioInfoPessoal;
import com.example.bankzy.dto.request.CriarUsuarioRequest;
import com.example.bankzy.dto.response.CriarUsuarioResponse;
import com.example.bankzy.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class UsuarioCriarContaServiceImpl implements UsuarioCriarContaService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioCriarContaServiceImpl(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    @Override
    public Usuario criarNovoUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    @Transactional
    @Override
    public CriarUsuarioResponse registrar(CriarUsuarioRequest criarUsuarioRequest) {
        // Parse da data de nascimento de String para LocalDate
        LocalDate dataNascimentoUsuario = LocalDate.parse(criarUsuarioRequest.dataNascimento());
        
        // Criar UsuarioInfoPessoal usando setters
        UsuarioInfoPessoal usuarioInfoPessoal = new UsuarioInfoPessoal();
        usuarioInfoPessoal.setUsuarioCpf(criarUsuarioRequest.cpf());
        usuarioInfoPessoal.setUsuarioDataNascimento(dataNascimentoUsuario);
        
        // Criar UsuarioContato (tem construtor público)
        UsuarioContato usuarioContato = new UsuarioContato(null, criarUsuarioRequest.email());
        
        // Criar e configurar o Usuario
        Usuario usuario = new Usuario();
        usuario.setNomeUsuario(criarUsuarioRequest.nomeCompleto());
        usuario.setUsuarioInfoPessoal(usuarioInfoPessoal);
        usuario.setUsuarioContato(usuarioContato);
        
        // Persistir no banco de dados
        Usuario usuarioSalvo = usuarioRepository.save(usuario);
        
        // Retornar a resposta
        return CriarUsuarioResponse.doModelo(usuarioSalvo);
    }
}

