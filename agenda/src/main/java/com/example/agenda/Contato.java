package com.example.agenda;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data // Agrupa @Getter, @Setter, @ToString, @RequiredArgsConstructor e @EqualsAndHashCode
@EqualsAndHashCode(of = {"nome", "telefone"}) // SOBRESCREVE o EqualsAndHashCode padrão do @Data
public class Contato {

    private int id;
    private String nome;
    private String telefone;
    private String email;

    // Construtores customizados continuam úteis para criar instâncias de forma limpa.
    // O @Data já cria um construtor padrão (sem argumentos), pois não há campos 'final'.
    public Contato(String nome, String telefone, String email) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    public Contato(String nome, String telefone) {
        this(nome, telefone, null);
    }
}