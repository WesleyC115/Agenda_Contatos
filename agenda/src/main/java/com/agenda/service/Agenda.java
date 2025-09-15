package com.agenda.service;

import com.agenda.entity.Contato;
import com.agenda.repository.ContatoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Agenda {

    private final ContatoRepository repository;

    public Agenda(ContatoRepository repository) {
        this.repository = repository;
    }

    public Contato adicionarContato(String nome, String telefone, String email) {
        if (nome == null || nome.trim().isEmpty() || telefone == null || telefone.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome e telefone não podem ser vazios.");
        }
        if (repository.findByNomeAndTelefone(nome, telefone).isPresent()) {
            throw new IllegalArgumentException("Contato com mesmo nome e telefone já existe.");
        }
        Contato contato = new Contato();
        contato.setNome(nome);
        contato.setTelefone(telefone);
        contato.setEmail(email);
        return repository.save(contato);
    }

    public List<Contato> listarTodos() {
        return repository.findAll();
    }

    public List<Contato> buscarPorNomeOuEmail(String termo) {
        return repository.findByNomeContainingOrEmailContaining(termo, termo);
    }

    public Contato editarContato(Long id, String nome, String telefone, String email) {
        Contato contato = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contato não encontrado"));

        if (nome != null && !nome.trim().isEmpty()) {
            contato.setNome(nome);
        }
        if (telefone != null && !telefone.trim().isEmpty()) {
            contato.setTelefone(telefone);
        }
        if (email != null) {
            contato.setEmail(email);
        }
        return repository.save(contato);
    }

    public void removerContato(Long id) {
        repository.deleteById(id);
    }
}