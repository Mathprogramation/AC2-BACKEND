package com.example.projetosistema.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FuncionarioDTO {
    private String nome;
    private String email;
    private String cargo;
    private Long setorId;  // era Integer — corrigido para Long (ID de Setor é Long)
}
