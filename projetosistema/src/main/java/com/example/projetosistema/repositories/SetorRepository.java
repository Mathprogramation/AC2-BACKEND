package com.example.projetosistema.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.projetosistema.models.Setor;

public interface SetorRepository extends JpaRepository<Setor, Long> {
    
    @Query("SELECT DISTINCT s FROM Setor s LEFT JOIN FETCH s.funcionarios")
    List<Setor> findAllComFuncionarios();

    Optional<Setor> findByNome(String nome);
}
