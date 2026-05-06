package com.example.projetosistema.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.projetosistema.DTO.DadosFuncionarioResumoDTO;
import com.example.projetosistema.DTO.DadosProjetoDTO;
import com.example.projetosistema.DTO.ProjetoDTO;
import com.example.projetosistema.exception.RecursoNaoEncontradoException;
import com.example.projetosistema.exception.ValidacaoException;
import com.example.projetosistema.models.Funcionario;
import com.example.projetosistema.models.Projeto;
import com.example.projetosistema.repositories.FuncionarioRepository;
import com.example.projetosistema.repositories.ProjetoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProjetoService {

    private final ProjetoRepository projetoRepository;
    private final FuncionarioRepository funcionarioRepository;

    @Transactional
    public void adicionar(ProjetoDTO dto) {
        validarProjetoDTO(dto);

        Projeto projeto = new Projeto();
        projeto.setNome(dto.getNome());
        projeto.setDescricao(dto.getDescricao());
        projeto.setDataInicio(dto.getDataInicio());
        projeto.setDataFim(dto.getDataFim());
        projeto.setStatus(dto.getStatus());

        projetoRepository.save(projeto);
    }

    @Transactional(readOnly = true)
    public DadosProjetoDTO buscarProjetoPorId(Long id) {   // CORRIGIDO: era Integer
        Projeto projeto = projetoRepository.findByIdComFuncionarios(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Projeto não encontrado com ID: " + id));

        return toDTO(projeto);
    }

    @Transactional
    public void vincularFuncionario(Long idProjeto, Long idFuncionario) {   // CORRIGIDO: era Integer
        Projeto projeto = projetoRepository.findByIdComFuncionarios(idProjeto)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Projeto não encontrado com ID: " + idProjeto));

        Funcionario funcionario = funcionarioRepository.findById(idFuncionario)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Funcionário não encontrado com ID: " + idFuncionario));

        boolean jaVinculado = projeto.getFuncionarios().stream()
            .anyMatch(f -> f.getId().equals(idFuncionario));

        if (jaVinculado) {
            throw new ValidacaoException("Funcionário já está vinculado a este projeto.");
        }

        projeto.getFuncionarios().add(funcionario);
        projetoRepository.save(projeto);
    }

    @Transactional(readOnly = true)
    public List<DadosProjetoDTO> listarTodos() {
        return projetoRepository.findAll().stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }

    private void validarProjetoDTO(ProjetoDTO dto) {
        if (dto.getNome() == null || dto.getNome().isBlank()) {
            throw new ValidacaoException("O nome do projeto é obrigatório.");
        }
        if (dto.getDataInicio() == null) {
            throw new ValidacaoException("A data de início é obrigatória.");
        }
        if (dto.getStatus() == null || dto.getStatus().isBlank()) {
            throw new ValidacaoException("O status do projeto é obrigatório.");
        }
        if (dto.getDataFim() != null && dto.getDataFim().isBefore(dto.getDataInicio())) {
            throw new ValidacaoException("A data de fim não pode ser anterior à data de início.");
        }
    }

    private DadosProjetoDTO toDTO(Projeto projeto) {
        List<DadosFuncionarioResumoDTO> funcionarios = projeto.getFuncionarios().stream()
            .map(f -> new DadosFuncionarioResumoDTO(f.getId(), f.getNome(), f.getEmail(), f.getCargo()))
            .collect(Collectors.toList());

        return new DadosProjetoDTO(
            projeto.getId(),
            projeto.getNome(),
            projeto.getDescricao(),
            projeto.getDataInicio(),
            projeto.getDataFim(),
            projeto.getStatus(),
            funcionarios
        );
    }
}
