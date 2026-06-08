package com.example.petshop.demo.controller;

import com.example.petshop.demo.entity.Atendimento;
import com.example.petshop.demo.repository.AtendimentoRepository;
import com.example.petshop.demo.repository.PetRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@Controller
@RequestMapping("/atendimentos")
public class AtendimentoController {

    private final AtendimentoRepository atendimentoRepository;
    private final PetRepository petRepository;

    public AtendimentoController(AtendimentoRepository atendimentoRepository,
                                  PetRepository petRepository) {
        this.atendimentoRepository = atendimentoRepository;
        this.petRepository = petRepository;
    }

    @GetMapping
    public String listarAtendimentos(Model model) {
        try {
            model.addAttribute("atendimentos", atendimentoRepository.findAllComPet());
        } catch (Exception e) {
            model.addAttribute("atendimentos", new ArrayList<Atendimento>());
        }
        return "atendimentos";
    }

    @GetMapping("/novo")
    public String novoAtendimento(Model model) {
        model.addAttribute("atendimento", new Atendimento());
        model.addAttribute("pets", petRepository.findAll());
        return "atendimento-form";
    }

    @GetMapping("/novo/{petId}")
    public String novoAtendimentoPorPet(@PathVariable Long petId, Model model) {
        Atendimento atendimento = new Atendimento();
        petRepository.findById(petId).ifPresent(atendimento::setPet);
        model.addAttribute("atendimento", atendimento);
        model.addAttribute("pets", petRepository.findAll());
        return "atendimento-form";
    }

    @GetMapping("/editar/{id}")
    public String editarAtendimento(@PathVariable Long id, Model model) {
        Atendimento atendimento = atendimentoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Atendimento nao encontrado"));
        model.addAttribute("atendimento", atendimento);
        model.addAttribute("pets", petRepository.findAll());
        return "atendimento-form";
    }

    @PostMapping("/salvar")
    public String salvarAtendimento(@ModelAttribute Atendimento atendimento) {
        atendimentoRepository.save(atendimento);
        return "redirect:/atendimentos";
    }

    @GetMapping("/excluir/{id}")
    public String excluirAtendimento(@PathVariable Long id) {
        atendimentoRepository.deleteById(id);
        return "redirect:/atendimentos";
    }

    @GetMapping("/historico/{petId}")
    public String historicoPet(@PathVariable Long petId, Model model) {
        petRepository.findById(petId).ifPresent(pet -> model.addAttribute("pet", pet));
        model.addAttribute("atendimentos", atendimentoRepository.findByPetId(petId));
        return "historico-pet";
    }
}