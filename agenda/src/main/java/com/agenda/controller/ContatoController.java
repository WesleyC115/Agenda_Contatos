package com.agenda.controller;

import com.agenda.entity.Contato;
import com.agenda.service.Agenda;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/contatos")
public class ContatoController {

    private final Agenda service;

    public ContatoController(Agenda service) {
        this.service = service;
    }

    @PostMapping
    public Contato criar(@RequestParam String nome, @RequestParam String telefone, @RequestParam(required = false) String email) {
        return service.adicionarContato(nome, telefone, email);
    }

    @GetMapping
    public List<Contato> listar(@RequestParam(required = false) String busca) {
        if (busca != null && !busca.isEmpty()) {
            return service.buscarPorNomeOuEmail(busca);
        }
        return service.listarTodos();
    }

    @PutMapping("/{id}")
    public Contato editar(@PathVariable Long id, @RequestParam(required = false) String nome,
                          @RequestParam(required = false) String telefone, @RequestParam(required = false) String email) {
        return service.editarContato(id, nome, telefone, email);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.removerContato(id);
    }
}