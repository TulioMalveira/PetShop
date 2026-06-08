package com.example.petshop.demo.repository;

import com.example.petshop.demo.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    
    // Esse método vai buscar clientes cujo nome contenha o termo digitado, ignorando maiúsculas/minúsculas
    List<Cliente> findByNomeContainingIgnoreCase(String nome);
}