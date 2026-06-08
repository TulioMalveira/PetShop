package com.example.petshop.demo.controller;

import com.example.petshop.demo.entity.Agendamento;
import com.example.petshop.demo.repository.AgendamentoRepository;
import com.example.petshop.demo.repository.ClienteRepository;
import com.example.petshop.demo.repository.PetRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@Controller
@RequestMapping("/agendamentos")
public class AgendamentoController {

    private final AgendamentoRepository agendamentoRepository;
    private final PetRepository petRepository;
    private final ClienteRepository clienteRepository;

    public AgendamentoController(AgendamentoRepository agendamentoRepository,
                                  PetRepository petRepository,
                                  ClienteRepository clienteRepository) {
        this.agendamentoRepository = agendamentoRepository;
        this.petRepository = petRepository;
        this.clienteRepository = clienteRepository;
    }

    @GetMapping
    public String listarAgendamentos(Model model) {
        try {
            model.addAttribute("agendamentos", agendamentoRepository.findAllComPetECliente());
        } catch (Exception e) {
            model.addAttribute("agendamentos", new ArrayList<Agendamento>());
        }
        return "agendamentos";
    }

    @GetMapping("/novo")
    public String novoAgendamento(Model model) {
        model.addAttribute("agendamento", new Agendamento());
        model.addAttribute("pets", petRepository.findAll());
        model.addAttribute("clientes", clienteRepository.findAll());
        return "agendamento-form";
    }

    @GetMapping("/editar/{id}")
    public String editarAgendamento(@PathVariable Long id, Model model) {
        Agendamento agendamento = agendamentoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Agendamento nao encontrado"));
        model.addAttribute("agendamento", agendamento);
        model.addAttribute("pets", petRepository.findAll());
        model.addAttribute("clientes", clienteRepository.findAll());
        return "agendamento-form";
    }

    @PostMapping("/salvar")
    public String salvarAgendamento(@ModelAttribute Agendamento agendamento) {
        agendamentoRepository.save(agendamento);
        return "redirect:/agendamentos";
    }

    @GetMapping("/excluir/{id}")
    public String excluirAgendamento(@PathVariable Long id) {
        agendamentoRepository.deleteById(id);
        return "redirect:/agendamentos";
    }
}