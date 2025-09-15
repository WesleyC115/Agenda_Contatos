package com.agenda.testes;

import com.agenda.entity.Contato;
import com.agenda.repository.ContatoRepository;
import com.agenda.service.Agenda;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.*;
import org.mockito.*;

import java.util.*;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@Epic("Gerenciamento de Agenda")
@Feature("Operações de Contato")
class AgendaTest {

    @Mock
    private ContatoRepository repository;

    @InjectMocks
    private Agenda service;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    @Story("Adicionar Contatos")
    @DisplayName("Deve adicionar um contato válido com sucesso")
    void deveAdicionarContatoValido() {
        Contato contato = new Contato(1L, "João Silva", "99999-0101", "joao@silva.com");
        when(repository.save(any(Contato.class))).thenReturn(contato);
        when(repository.findByNomeAndTelefone(anyString(), anyString())).thenReturn(Optional.empty());

        Contato criado = service.adicionarContato("João Silva", "99999-0101", "joao@silva.com");

        assertNotNull(criado);
        assertEquals("João Silva", criado.getNome());
        verify(repository, times(1)).save(any(Contato.class));
    }

    @Test
    @Story("Adicionar Contatos")
    @DisplayName("Deve lançar exceção ao adicionar contato com dados inválidos")
    void deveLancarExcecaoAoAdicionarContatoInvalido() {
        assertThrows(IllegalArgumentException.class, () -> service.adicionarContato("", "99999-0101", null));
    }

    @Test
    @Story("Adicionar Contatos")
    @DisplayName("Deve lançar exceção ao adicionar contato duplicado")
    void deveLancarExcecaoAoAdicionarContatoDuplicado() {
        when(repository.findByNomeAndTelefone("José Santos", "88888-0202")).thenReturn(Optional.of(new Contato()));
        assertThrows(IllegalArgumentException.class, () -> service.adicionarContato("José Santos", "88888-0202", "jose@santos.com"));
    }

    @Test
    @Story("Listar Contatos")
    @DisplayName("Deve listar todos os contatos existentes")
    void deveListarTodosOsContatos() {
        Contato c1 = new Contato(1L, "Maria Oliveira", "77777-0303", "maria@oliveira.com");
        Contato c2 = new Contato(2L, "Pedro Souza", "66666-0404", "pedro@souza.com");
        when(repository.findAll()).thenReturn(Arrays.asList(c1, c2));

        List<Contato> contatos = service.listarTodos();

        assertEquals(2, contatos.size());
        verify(repository, times(1)).findAll();
    }

    @Test
    @Story("Listar Contatos")
    @DisplayName("Deve buscar e retornar contatos por nome")
    void deveBuscarContatoPorNome() {
        Contato c1 = new Contato(1L, "Carlos Pereira", "55555-0505", "carlos@pereira.com");
        when(repository.findByNomeContainingOrEmailContaining("Carlos", "Carlos")).thenReturn(Collections.singletonList(c1));

        List<Contato> contatos = service.buscarPorNomeOuEmail("Carlos");

        assertEquals(1, contatos.size());
        assertEquals("Carlos Pereira", contatos.get(0).getNome());
    }

    @Test
    @Story("Editar Contatos")
    @DisplayName("Deve editar um contato existente com sucesso")
    void deveEditarUmContatoExistente() {
        Contato contatoOriginal = new Contato(1L, "Antônio Costa", "44444-0606", "antonio@costa.com");
        when(repository.findById(1L)).thenReturn(Optional.of(contatoOriginal));

        Contato contatoAtualizado = new Contato(1L, "Francisco Alves", "44444-0606", "francisco@alves.com");
        when(repository.save(any(Contato.class))).thenReturn(contatoAtualizado);

        Contato resultado = service.editarContato(1L, "Francisco Alves", null, "francisco@alves.com");

        assertEquals("Francisco Alves", resultado.getNome());
        assertEquals("francisco@alves.com", resultado.getEmail());
    }

    @Test
    @Story("Editar Contatos")
    @DisplayName("Deve lançar erro ao tentar atualizar um contato que não existe")
    void deveLancarErroAoTentarAtualizarContatoInexistente() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> service.editarContato(99L, "Nome", "Telefone", "Email"));
    }

    @Test
    @Story("Remover Contatos")
    @DisplayName("Deve remover um contato existente com sucesso")
    void deveRemoverContatoExistente() {
        doNothing().when(repository).deleteById(1L);
        assertDoesNotThrow(() -> service.removerContato(1L));
        verify(repository, times(1)).deleteById(1L);
    }
}