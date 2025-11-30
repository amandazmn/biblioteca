package com.biblioteca.service;

import com.biblioteca.model.Livro;
import com.biblioteca.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    private final LivroRepository repo;

    public LivroService(LivroRepository repo) {
        this.repo = repo;
    }

    public List<Livro> listarTodos() {
        return repo.findAll();
    }

    public List<Livro> buscar(String q) {
        return repo.findByTituloContainingIgnoreCaseOrAutorContainingIgnoreCase(q, q);
    }

    public Optional<Livro> buscarPorId(Long id) {
        return repo.findById(id);
    }

    public Livro salvar(Livro livro) {
        return repo.save(livro);
    }

    public void deletar(Long id) {
        repo.deleteById(id);
    }
}
