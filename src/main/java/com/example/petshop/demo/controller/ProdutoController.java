package com.example.petshop.demo.controller;
import com.example.petshop.demo.entity.Produto;
import com.example.petshop.demo.repository.ProdutoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/estoque")
public class ProdutoController {

    private final ProdutoRepository produtoRepository;

    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @GetMapping
    public String listarProdutos(Model model) {
        try {
            List<Produto> produtos = produtoRepository.findAll();
            List<Produto> abaixoMinimo = produtoRepository.findProdutosAbaixoDoEstoqueMinimo();
            model.addAttribute("produtos", produtos);
            model.addAttribute("abaixoMinimo", abaixoMinimo);
        } catch (Exception e) {
            model.addAttribute("produtos", new ArrayList<Produto>());
            model.addAttribute("abaixoMinimo", new ArrayList<Produto>());
        }
        return "estoque";
    }

    @GetMapping("/novo")
    public String novoProduto(Model model) {
        model.addAttribute("produto", new Produto());
        return "produto-form";
    }

    @GetMapping("/editar/{id}")
    public String editarProduto(@PathVariable Long id, Model model) {
        Produto produto = produtoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Produto nao encontrado"));
        model.addAttribute("produto", produto);
        return "produto-form";
    }

    @PostMapping("/salvar")
    public String salvarProduto(@ModelAttribute Produto produto) {
        produtoRepository.save(produto);
        return "redirect:/estoque";
    }

    @GetMapping("/excluir/{id}")
    public String excluirProduto(@PathVariable Long id) {
        produtoRepository.deleteById(id);
        return "redirect:/estoque";
    }
}