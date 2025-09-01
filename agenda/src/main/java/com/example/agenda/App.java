package com.example.agenda;

public class App {
    public static void main(String[] args) {
        Agenda agenda = new Agenda();
        System.out.println("Agenda de Contatos Iniciada!");

        // Exemplo de uso
        try {
            agenda.adicionarContato(new Contato("Maria Silva", "11987654321", "maria@email.com"));
            agenda.adicionarContato(new Contato("João Souza", "21912345678"));
            System.out.println("Contatos adicionados com sucesso.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        System.out.println("\n--- Listando todos os contatos ---");
        agenda.listarContatos().forEach(System.out::println);

        System.out.println("\n--- Editando contato ---");
        try {
            agenda.editarContato(1, "Maria Santos", "11999998888", "maria.santos@email.com");
            System.out.println("Contato de Maria editado:");
            System.out.println(agenda.buscarPorNome("Maria").get(0));
        } catch (Exception e) {
            System.out.println("Erro ao editar: " + e.getMessage());
        }

        System.out.println("\n--- Removendo contato ---");
        try {
            agenda.removerContato(2);
            System.out.println("Contato de João removido.");
        } catch(Exception e) {
            System.out.println("Erro ao remover: " + e.getMessage());
        }

        System.out.println("\n--- Lista final de contatos ---");
        agenda.listarContatos().forEach(System.out::println);
    }
}