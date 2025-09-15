package com.agenda.repository;

import com.agenda.entity.Contato;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ContatoRepository extends JpaRepository<Contato, Long> {
    Optional<Contato> findByNomeAndTelefone(String nome, String telefone);
    List<Contato> findByNomeContainingOrEmailContaining(String nome, String email);
}