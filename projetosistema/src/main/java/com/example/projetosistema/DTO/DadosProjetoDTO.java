package com.example.projetosistema.DTO;

import java.time.LocalDate;
import java.util.List;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class DadosProjetoDTO {
    private Long id;       // era Integer — corrigido para Long (igual à entidade)
    private String nome;
    private String descricao;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private String status;
    private List<DadosFuncionarioResumoDTO> funcionarios;
}
