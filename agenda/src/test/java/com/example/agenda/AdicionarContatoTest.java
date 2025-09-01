package com.example.agenda;


import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Gerenciamento de Agenda")
@Feature("Contatos")
@DisplayName("Testes de Adição de Contatos")
public class AdicionarContatoTest {

    private Agenda agenda;

    @BeforeEach
    void setUp() {
        agenda = new Agenda();
    }

    @Test
    @Story("Adicionar um novo contato")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Deve adicionar um contato válido com sucesso")
    @Description("Este teste verifica se um contato com nome, telefone e e-mail é adicionado corretamente.")
    void deveAdicionarContatoValido() {
        step1_DadoUmContatoValido();
        step2_QuandoAdicionarOContato();
        step3_EntaoOContatoDeveEstarNaLista();
    }

    @Step("Dado que eu tenho um contato válido (nome, telefone, e-mail)")
    private void step1_DadoUmContatoValido() {}

    @Step("Quando eu adiciono o contato na agenda")
    private void step2_QuandoAdicionarOContato() {
        agenda.adicionarContato(new Contato("Carlos", "123456789", "carlos@email.com"));
    }

    @Step("Então o contato deve ser adicionado à lista de contatos")
    private void step3_EntaoOContatoDeveEstarNaLista() {
        assertEquals(1, agenda.listarContatos().size());
        assertEquals("Carlos", agenda.listarContatos().get(0).getNome());
    }

    @Test
    @Story("Tentar adicionar contato inválido")
    @DisplayName("Deve lançar exceção ao adicionar contato com nome vazio")
    void deveLancarExcecaoAoAdicionarContatoComNomeVazio() {
        assertThrows(IllegalArgumentException.class, () -> {
            agenda.adicionarContato(new Contato("", "123456789"));
        });
    }

    @Test
    @Story("Tentar adicionar contato inválido")
    @DisplayName("Deve lançar exceção ao adicionar contato com telefone vazio")
    void deveLancarExcecaoAoAdicionarContatoComTelefoneVazio() {
        assertThrows(IllegalArgumentException.class, () -> {
            agenda.adicionarContato(new Contato("Ana", ""));
        });
    }

    @Test
    @Story("Evitar duplicatas")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Deve lançar exceção ao adicionar contato duplicado")
    void deveLancarExcecaoAoAdicionarContatoDuplicado() {
        agenda.adicionarContato(new Contato("Bia", "987654321"));
        assertThrows(IllegalArgumentException.class, () -> {
            agenda.adicionarContato(new Contato("Bia", "987654321"));
        });
    }
}