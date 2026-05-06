package com.example.projetosistema.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.projetosistema.models.Funcionario;
import com.example.projetosistema.models.Projeto;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {

    @Query("SELECT DISTINCT p FROM Projeto p LEFT JOIN FETCH p.funcionarios f2 JOIN p.funcionarios f WHERE f.id = :idFuncionario")
    List<Projeto> findProjetosByFuncionarioId(@Param("idFuncionario") Long idFuncionario);

    Optional<Funcionario> findByEmail(String email);
}
