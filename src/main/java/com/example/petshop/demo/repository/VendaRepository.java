package com.example.petshop.demo.repository;

import com.example.petshop.demo.entity.Venda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface VendaRepository extends JpaRepository<Venda, Long> {

    @Query("SELECT v FROM Venda v LEFT JOIN FETCH v.cliente LEFT JOIN FETCH v.itens")
    List<Venda> findAllComItens();
}