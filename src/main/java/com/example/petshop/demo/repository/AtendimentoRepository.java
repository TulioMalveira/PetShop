package com.example.petshop.demo.repository;

import com.example.petshop.demo.entity.Atendimento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AtendimentoRepository extends JpaRepository<Atendimento, Long> {

    @Query("SELECT a FROM Atendimento a LEFT JOIN FETCH a.pet WHERE a.pet.id = :petId ORDER BY a.data DESC")
    List<Atendimento> findByPetId(@Param("petId") Long petId);

    @Query("SELECT a FROM Atendimento a LEFT JOIN FETCH a.pet")
    List<Atendimento> findAllComPet();
}