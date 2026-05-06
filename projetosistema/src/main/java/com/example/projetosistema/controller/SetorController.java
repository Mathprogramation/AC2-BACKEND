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

import com.example.projetosistema.DTO.DadosSetorDTO;
import com.example.projetosistema.DTO.SetorDTO;
import com.example.projetosistema.service.SetorService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/setores")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class SetorController {

    private final SetorService setorService;

    @PostMapping
    public ResponseEntity<Void> adicionar(@RequestBody SetorDTO setor) {
        setorService.adicionar(setor);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/{idSetor}")
    public ResponseEntity<DadosSetorDTO> buscarSetorPorId(@PathVariable Long idSetor) {
        // era Integer — corrigido para Long
        DadosSetorDTO dadosSetor = setorService.buscarSetorPorId(idSetor);
        return ResponseEntity.ok(dadosSetor);
    }

    @GetMapping
    public ResponseEntity<List<DadosSetorDTO>> listarTodos() {
        return ResponseEntity.ok(setorService.listarTodosComFuncionarios());
    }
}
