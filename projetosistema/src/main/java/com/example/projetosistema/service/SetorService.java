package com.example.projetosistema.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.projetosistema.DTO.DadosFuncionarioResumoDTO;
import com.example.projetosistema.DTO.DadosSetorDTO;
import com.example.projetosistema.DTO.SetorDTO;
import com.example.projetosistema.exception.RecursoNaoEncontradoException;
import com.example.projetosistema.exception.ValidacaoException;
import com.example.projetosistema.models.Setor;
import com.example.projetosistema.repositories.SetorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SetorService {

    private final SetorRepository setorRepository;

    @Transactional
    public void adicionar(SetorDTO dto) {
        if (dto.getNome() == null || dto.getNome().isBlank()) {
            throw new ValidacaoException("O nome do setor é obrigatório.");
        }

        setorRepository.findByNome(dto.getNome()).ifPresent(s -> {
            throw new ValidacaoException("Já existe um setor com o nome: " + dto.getNome());
        });

        Setor setor = new Setor();
        setor.setNome(dto.getNome());
        setor.setDescricao(dto.getDescricao());

        setorRepository.save(setor);
    }

    @Transactional(readOnly = true)
    public DadosSetorDTO buscarSetorPorId(Long idSetor) {   // CORRIGIDO: era Integer
        Setor setor = setorRepository.findById(idSetor)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Setor não encontrado com ID: " + idSetor));

        return toDTO(setor);
    }

    @Transactional(readOnly = true)
    public List<DadosSetorDTO> listarTodosComFuncionarios() {
        return setorRepository.findAllComFuncionarios().stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }

    private DadosSetorDTO toDTO(Setor setor) {
        List<DadosFuncionarioResumoDTO> funcionarios = setor.getFuncionarios().stream()
            .map(f -> new DadosFuncionarioResumoDTO(f.getId(), f.getNome(), f.getEmail(), f.getCargo()))
            .collect(Collectors.toList());

        return new DadosSetorDTO(setor.getId(), setor.getNome(), setor.getDescricao(), funcionarios);
    }
}
