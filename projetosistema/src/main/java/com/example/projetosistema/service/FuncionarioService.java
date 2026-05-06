package com.example.projetosistema.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.projetosistema.DTO.DadosFuncionarioResumoDTO;
import com.example.projetosistema.DTO.DadosProjetoDTO;
import com.example.projetosistema.DTO.FuncionarioDTO;
import com.example.projetosistema.exception.RecursoNaoEncontradoException;
import com.example.projetosistema.exception.ValidacaoException;
import com.example.projetosistema.models.Funcionario;
import com.example.projetosistema.models.Projeto;
import com.example.projetosistema.models.Setor;
import com.example.projetosistema.repositories.FuncionarioRepository;
import com.example.projetosistema.repositories.SetorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FuncionarioService {

    private final FuncionarioRepository funcionarioRepository;
    private final SetorRepository setorRepository;

    @Transactional
    public void adicionar(FuncionarioDTO dto) {
        validarFuncionarioDTO(dto);

        funcionarioRepository.findByEmail(dto.getEmail()).ifPresent(f -> {
            throw new ValidacaoException("Já existe um funcionário com o e-mail: " + dto.getEmail());
        });

        Funcionario funcionario = new Funcionario();
        funcionario.setNome(dto.getNome());
        funcionario.setEmail(dto.getEmail());
        funcionario.setCargo(dto.getCargo());

        if (dto.getSetorId() != null) {
            Setor setor = setorRepository.findById(dto.getSetorId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Setor não encontrado com ID: " + dto.getSetorId()));
            funcionario.setSetor(setor);
        }

        funcionarioRepository.save(funcionario);
    }

    
    @Transactional(readOnly = true)
    public List<DadosProjetoDTO> buscarProjetos(Long idFuncionario) {
        if (!funcionarioRepository.existsById(idFuncionario)) {
            throw new RecursoNaoEncontradoException("Funcionário não encontrado com ID: " + idFuncionario);
        }

        List<Projeto> projetos = funcionarioRepository.findProjetosByFuncionarioId(idFuncionario);

        return projetos.stream()
            .map(p -> new DadosProjetoDTO(
                p.getId(),
                p.getNome(),
                p.getDescricao(),
                p.getDataInicio(),
                p.getDataFim(),
                p.getStatus(),
                p.getFuncionarios().stream()
                    .map(f -> new DadosFuncionarioResumoDTO(f.getId(), f.getNome(), f.getEmail(), f.getCargo()))
                    .collect(Collectors.toList())
            ))
            .collect(Collectors.toList());
    }

    private void validarFuncionarioDTO(FuncionarioDTO dto) {
        if (dto.getNome() == null || dto.getNome().isBlank()) {
            throw new ValidacaoException("O nome do funcionário é obrigatório.");
        }
        if (dto.getEmail() == null || dto.getEmail().isBlank()) {
            throw new ValidacaoException("O e-mail do funcionário é obrigatório.");
        }
        if (!dto.getEmail().contains("@")) {
            throw new ValidacaoException("O e-mail informado é inválido.");
        }
    }
}
