package com.example.petshop.demo.repository;

import com.example.petshop.demo.entity.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {

    @Query("SELECT a FROM Agendamento a LEFT JOIN FETCH a.pet LEFT JOIN FETCH a.cliente")
    List<Agendamento> findAllComPetECliente();
}