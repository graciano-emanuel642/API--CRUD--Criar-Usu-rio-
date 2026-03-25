package com.yindula.cadastrarusuario.controller;

import com.yindula.cadastrarusuario.dto.UsuarioRequestDTO;
import com.yindula.cadastrarusuario.dto.UsuarioResponseDTO;
import com.yindula.cadastrarusuario.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService service;

    @PostMapping("/cadastrar")
    public ResponseEntity<String> criarVarios(@RequestBody List<UsuarioRequestDTO> dtos) {
        service.criarVarios(dtos);
        return ResponseEntity.status(HttpStatus.CREATED).body("Usuários criados com sucesso!");
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>> listar() {
        List<UsuarioResponseDTO> usuarios = service.listar();
        return ResponseEntity.status(HttpStatus.OK).body(usuarios);
    }
    @PutMapping("/{id}")
    public ResponseEntity<String> atualizar(@PathVariable Long id, @RequestBody UsuarioRequestDTO dto) {
        service.atualizar(id, dto);
        return ResponseEntity.status(HttpStatus.OK).body("Nome e senha atualizados com sucesso!");
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.status(HttpStatus.OK).body("Usuário excluído com sucesso!");
    }
}
