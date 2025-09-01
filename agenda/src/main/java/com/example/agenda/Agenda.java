package com.example.agenda;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

public class Agenda {
    private final List<Contato> contatos;
    private int proximoId = 1; // Contador de ID movido para a classe Agenda

    public Agenda() {
        this.contatos = new ArrayList<>();
    }

    public void adicionarContato(Contato contato) {
        if (contato.getNome() == null || contato.getNome().isBlank() ||
                contato.getTelefone() == null || contato.getTelefone().isBlank()) {
            throw new IllegalArgumentException("Nome e telefone são obrigatórios.");
        }

        if (contatos.contains(contato)) {
            throw new IllegalArgumentException("Contato com mesmo nome e telefone já existe.");
        }

        // Atribui um novo ID ao contato antes de adicioná-lo
        contato.setId(proximoId++);
        contatos.add(contato);
    }

    // ... o restante da classe permanece exatamente o mesmo ...

    public List<Contato> listarContatos() {
        return new ArrayList<>(contatos);
    }

    public List<Contato> buscarPorNome(String nome) {
        return contatos.stream()
                .filter(c -> c.getNome().toLowerCase().contains(nome.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Contato> buscarPorEmail(String email) {
        return contatos.stream()
                .filter(c -> c.getEmail() != null && c.getEmail().toLowerCase().contains(email.toLowerCase()))
                .collect(Collectors.toList());
    }

    public void editarContato(int id, String novoNome, String novoTelefone, String novoEmail) {
        Contato contatoParaEditar = contatos.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Contato com ID " + id + " não encontrado."));

        if (novoNome == null || novoNome.isBlank() || novoTelefone == null || novoTelefone.isBlank()) {
            throw new IllegalArgumentException("Nome e telefone não podem ser vazios na edição.");
        }

        contatoParaEditar.setNome(novoNome);
        contatoParaEditar.setTelefone(novoTelefone);
        contatoParaEditar.setEmail(novoEmail);
    }

    public void removerContato(int id) {
        boolean removido = contatos.removeIf(c -> c.getId() == id);
        if (!removido) {
            throw new NoSuchElementException("Contato com ID " + id + " não encontrado para remoção.");
        }
    }
}