package com.example.petshop.demo.controller;

import com.example.petshop.demo.entity.Pet;
import com.example.petshop.demo.repository.ClienteRepository;
import com.example.petshop.demo.repository.PetRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.UUID;

@Controller
@RequestMapping("/pets")
public class PetController {

    private final PetRepository petRepository;
    private final ClienteRepository clienteRepository;

    public PetController(PetRepository petRepository, ClienteRepository clienteRepository) {
        this.petRepository = petRepository;
        this.clienteRepository = clienteRepository;
    }

    @GetMapping
    public String listarPets(Model model) {
        try {
            model.addAttribute("pets", petRepository.findAll());
        } catch (Exception e) {
            model.addAttribute("pets", new ArrayList<Pet>());
        }
        return "pets";
    }

    @GetMapping("/novo")
    public String novoPetForm(Model model) {
        model.addAttribute("pet", new Pet());
        model.addAttribute("clientes", clienteRepository.findAll());
        return "pet-form";
    }

    @GetMapping("/editar/{id}")
    public String editarPetForm(@PathVariable Long id, Model model) {
        Pet pet = petRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Pet não encontrado"));
        model.addAttribute("pet", pet);
        model.addAttribute("clientes", clienteRepository.findAll());
        return "pet-form";
    }

    @PostMapping("/salvar")
    public String salvarPet(@ModelAttribute Pet pet,
                            @RequestParam("arquivoFoto") MultipartFile arquivo) throws IOException {
        if (!arquivo.isEmpty()) {
            String nomeArquivo = UUID.randomUUID() + "_" + arquivo.getOriginalFilename();
            Path destino = Paths.get("src/main/resources/static/fotos/" + nomeArquivo);
            Files.createDirectories(destino.getParent());
            Files.copy(arquivo.getInputStream(), destino, StandardCopyOption.REPLACE_EXISTING);
            pet.setFoto("/fotos/" + nomeArquivo);
        }
        petRepository.save(pet);
        return "redirect:/pets";
    }

    @GetMapping("/excluir/{id}")
    public String excluirPet(@PathVariable Long id) {
        petRepository.deleteById(id);
        return "redirect:/pets";
    }
}