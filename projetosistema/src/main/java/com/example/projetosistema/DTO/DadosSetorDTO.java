package com.example.projetosistema.DTO;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DadosSetorDTO {
    private Long id;       // era Integer — corrigido para Long (igual à entidade)
    private String nome;
    private String descricao;
    private List<DadosFuncionarioResumoDTO> funcionarios;
}
