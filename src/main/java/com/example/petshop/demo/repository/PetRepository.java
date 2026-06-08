package com.example.petshop.demo.repository;

import com.example.petshop.demo.entity.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PetRepository extends JpaRepository<Pet, Long> {
    
    // Busca os pets pelo nome ignorando maiúsculas e minúsculas
    List<Pet> findByNomeContainingIgnoreCase(String nome);
}