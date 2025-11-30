package com.biblioteca.controller;

import com.biblioteca.model.Livro;
import com.biblioteca.service.LivroService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/livros")
public class WebController {

    private final LivroService service;

    public WebController(LivroService service) {
        this.service = service;
    }

    @GetMapping
    public String listar(Model model,
                         @RequestParam(value = "q", required = false) String q) {

        if (q != null && !q.isBlank()) {
            model.addAttribute("livros", service.buscar(q));
        } else {
            model.addAttribute("livros", service.listarTodos());
        }

        model.addAttribute("q", q);
        return "livros/list";
    }

    @GetMapping("/novo")
    public String novoForm(Model model) {
        model.addAttribute("livro", new Livro());
        return "livros/form";
    }

    @PostMapping
    public String salvar(@Valid @ModelAttribute Livro livro, BindingResult br) {
        if (br.hasErrors()) {
            return "livros/form";
        }
        service.salvar(livro);
        return "redirect:/livros";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        return service.buscarPorId(id)
                .map(livro -> {
                    model.addAttribute("livro", livro);
                    return "livros/form";
                })
                .orElse("redirect:/livros");
    }

    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        service.deletar(id);
        return "redirect:/livros";
    }
}
