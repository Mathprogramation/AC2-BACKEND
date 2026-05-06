package com.example.projetosistema.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.projetosistema.DTO.DadosProjetoDTO;
import com.example.projetosistema.DTO.FuncionarioDTO;
import com.example.projetosistema.service.FuncionarioService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/projetos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProjetoController {

    private final FuncionarioService funcionarioService;

    @PostMapping
    public ResponseEntity<Void> adicionar(@RequestBody FuncionarioDTO funcionario) {
        funcionarioService.adicionar(funcionario);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/{idFuncionario}/projetos")
    public ResponseEntity<List<DadosProjetoDTO>> buscarProjetos(@PathVariable Long idFuncionario) {
        // era Integer — corrigido para Long
        List<DadosProjetoDTO> projetos = funcionarioService.buscarProjetos(idFuncionario);
        return ResponseEntity.ok(projetos);
    }
}
