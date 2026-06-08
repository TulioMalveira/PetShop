package com.example.petshop.demo.controller;

import com.example.petshop.demo.entity.*;
import com.example.petshop.demo.repository.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/vendas")
public class VendaController {

    private final VendaRepository vendaRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public VendaController(VendaRepository vendaRepository,
                           ClienteRepository clienteRepository,
                           ProdutoRepository produtoRepository) {
        this.vendaRepository = vendaRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    @GetMapping
    public String listarVendas(Model model) {
        try {
            model.addAttribute("vendas", vendaRepository.findAllComItens());
        } catch (Exception e) {
            model.addAttribute("vendas", new ArrayList<Venda>());
        }
        return "vendas";
    }

    @GetMapping("/novo")
    public String novaVenda(Model model) {
        model.addAttribute("venda", new Venda());
        model.addAttribute("clientes", clienteRepository.findAll());
        model.addAttribute("produtos", produtoRepository.findAll());
        return "venda-form";
    }

    @PostMapping("/salvar")
    public String salvarVenda(
            @RequestParam Long clienteId,
            @RequestParam String data,
            @RequestParam String formaPagamento,
            @RequestParam(required = false) String observacoes,
            @RequestParam List<Long> produtoIds,
            @RequestParam List<Integer> quantidades,
            RedirectAttributes redirect) {

        Venda venda = new Venda();
        venda.setData(data);
        venda.setFormaPagamento(formaPagamento);
        venda.setObservacoes(observacoes);
        venda.setCliente(clienteRepository.findById(clienteId).orElse(null));

        List<ItemVenda> itens = new ArrayList<>();
        double total = 0.0;

        for (int i = 0; i < produtoIds.size(); i++) {
            Long produtoId = produtoIds.get(i);
            Integer qtd = quantidades.get(i);

            if (produtoId == null || qtd == null || qtd <= 0) continue;

            Produto produto = produtoRepository.findById(produtoId).orElse(null);
            if (produto == null) continue;

            if (produto.getQuantidade() < qtd) {
                redirect.addFlashAttribute("erro",
                    "Estoque insuficiente para o produto: " + produto.getNome());
                return "redirect:/vendas/novo";
            }

            // Baixa o estoque
            produto.setQuantidade(produto.getQuantidade() - qtd);
            produtoRepository.save(produto);

            ItemVenda item = new ItemVenda();
            item.setQuantidade(qtd);
            item.setPrecoUnitario(produto.getPreco());
            item.setSubtotal(produto.getPreco() * qtd);
            item.setProduto(produto);
            item.setVenda(venda);
            itens.add(item);

            total += item.getSubtotal();
        }

        venda.setItens(itens);
        venda.setTotalVenda(total);
        vendaRepository.save(venda);

        return "redirect:/vendas";
    }

    @GetMapping("/excluir/{id}")
    public String excluirVenda(@PathVariable Long id) {
        vendaRepository.deleteById(id);
        return "redirect:/vendas";
    }

    @GetMapping("/comprovante/{id}")
    public String comprovante(@PathVariable Long id, Model model) {
        Venda venda = vendaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Venda nao encontrada"));
        model.addAttribute("venda", venda);
        return "comprovante";
    }
}