package com.example.projetosistema.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DadosFuncionarioResumoDTO {
    private Long id;       // era Integer — corrigido para Long (igual à entidade)
    private String nome;
    private String email;
    private String cargo;
}
