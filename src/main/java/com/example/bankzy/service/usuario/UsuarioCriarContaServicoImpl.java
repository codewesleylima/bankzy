package com.example.bankzy.service.usuario;

import com.example.bankzy.domain.usuario.Usuario;
import com.example.bankzy.domain.usuario.UsuarioContato;
import com.example.bankzy.domain.usuario.UsuarioInfoPessoal;
import com.example.bankzy.dto.request.CriarUsuarioRequisicao;
import com.example.bankzy.dto.response.CriarUsuarioResposta;
import com.example.bankzy.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class UsuarioCriarContaServicoImpl implements UsuarioCriarContaServico {

    private final UsuarioRepository usuarioRepository;

    public UsuarioCriarContaServicoImpl(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    @Override
    public Usuario criarNovoUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    @Transactional
    @Override
    public CriarUsuarioResposta registrar(CriarUsuarioRequisicao criarUsuarioRequisicao) {
        // Parse da data de nascimento de String para LocalDate
        LocalDate dataAnalise = LocalDate.parse(criarUsuarioRequisicao.dataNascimento());
        
        // Criar UsuarioInfoPessoal usando setters (já que o construtor é protegido)
        UsuarioInfoPessoal usuarioInfoPessoal = new UsuarioInfoPessoal();
        usuarioInfoPessoal.setUsuarioCpf(criarUsuarioRequisicao.cpf());
        usuarioInfoPessoal.setUsuarioDataNascimento(dataAnalise);
        
        // Criar UsuarioContato (tem construtor público)
        UsuarioContato usuarioContato = new UsuarioContato(null, criarUsuarioRequisicao.email());
        
        // Criar e configurar o Usuario
        Usuario usuario = new Usuario();
        usuario.setNomeUsuario(criarUsuarioRequisicao.nomeCompleto());
        usuario.setUsuarioInfoPessoal(usuarioInfoPessoal);
        usuario.setUsuarioContato(usuarioContato);
        
        // Persistir no banco de dados
        Usuario usuarioSalvo = usuarioRepository.save(usuario);
        
        // Retornar a resposta
        return CriarUsuarioResposta.deModelo(usuarioSalvo);
    }
}
