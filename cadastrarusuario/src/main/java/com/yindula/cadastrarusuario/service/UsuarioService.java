package com.yindula.cadastrarusuario.service;

import com.yindula.cadastrarusuario.dto.UsuarioRequestDTO;
import com.yindula.cadastrarusuario.dto.UsuarioResponseDTO;
import com.yindula.cadastrarusuario.entity.Usuario;
import com.yindula.cadastrarusuario.exception.EmailJaCadastradoException;
import com.yindula.cadastrarusuario.exception.TelefoneJaCadastradoException;
import com.yindula.cadastrarusuario.exception.UsuarioNaoEncontradoException;
import com.yindula.cadastrarusuario.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    // Criar usuário
    public UsuarioResponseDTO criar(UsuarioRequestDTO dto) {
        repository.findByEmail(dto.getEmail())
                .ifPresent(u -> { throw new EmailJaCadastradoException(dto.getEmail()); });

        repository.findByTelefone(dto.getTelefone())
                .ifPresent(u -> { throw new TelefoneJaCadastradoException(dto.getTelefone()); });

        Usuario usuario = new Usuario(null,
                dto.getNome(),
                dto.getTelefone(),
                dto.getEmail(),
                dto.getSenha()
        );

        usuario = repository.save(usuario);
        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getNome(),
                usuario.getTelefone(),
                usuario.getEmail()
        );
    }

    // Listar usuários
    public List<UsuarioResponseDTO> listar() {
        return repository.findAll()
                .stream()
                .map(u -> new UsuarioResponseDTO(
                        u.getId(),
                        u.getNome(),
                        u.getTelefone(),
                        u.getEmail()
                ))
                .collect(Collectors.toList());
    }

    // Atualizar usuário pelo id (somente nome e senha)
    public UsuarioResponseDTO atualizar(Long id, UsuarioRequestDTO dto) {
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new UsuarioNaoEncontradoException(id));

        usuario.setNome(dto.getNome());
        usuario.setSenha(dto.getSenha());

        usuario = repository.save(usuario);

        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getNome(),
                usuario.getTelefone(),
                usuario.getEmail()
        );
    }

    // Deletar usuário pelo id
    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new UsuarioNaoEncontradoException(id);
        }
        repository.deleteById(id);
    }

    // Criar vários usuários
    public void criarVarios(List<UsuarioRequestDTO> dtos) {
        for (UsuarioRequestDTO dto : dtos) {
            repository.findByEmail(dto.getEmail())
                    .ifPresent(u -> { throw new EmailJaCadastradoException(dto.getEmail()); });

            repository.findByTelefone(dto.getTelefone())
                    .ifPresent(u -> { throw new TelefoneJaCadastradoException(dto.getTelefone()); });

            Usuario usuario = new Usuario(null,
                    dto.getNome(),
                    dto.getTelefone(),
                    dto.getEmail(),
                    dto.getSenha()
            );

            repository.save(usuario);
        }
    }
}
