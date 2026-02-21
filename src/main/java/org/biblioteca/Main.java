package org.biblioteca;

import org.biblioteca.dtos.*;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        biblioteca.adicionarAutores();
        biblioteca.adicionarLivros();
        biblioteca.adicionarClientes();

        boolean sair = false;

        do {
            System.out.println("Escolha uma opção:");
            System.out.println("1 - Cadastrar Livro");
            System.out.println("2 - Emprestar Livro");
            System.out.println("3 - Devolver Livro");
            System.out.println("4 - Listar Livros Disponíveis");
            System.out.println("5 - Listar Livros Emprestados");
            System.out.println("6 - Listar Clientes cadastrados");
            System.out.println("7 - Cadastrar novo cliente");
            System.out.println("8 - Consultar livros emprestados por um cliente");
            System.out.println("9 - Consultar livros por autor");
            System.out.println("10 - Consultar livros adicionados recentemente");
            System.out.println("11 - Consultar livros por genero");
            System.out.println("12 - Sair");

            int opcao = scanner.nextInt();
            switch (opcao) {
                case 1:
                    System.out.println("Qual o nome do livro?");
                    String nomeLivro = scanner.next();

                    System.out.println("Qual o autor do livro?");
                    String autorLivro = scanner.next();

                    System.out.println("Qual o gênero do livro?");
                    System.out.println("Escolha TERROR, FICCAO, ROMANCE ou AVENTURA");
                    String generoLivro = scanner.next();

                    cadastrarLivro(biblioteca, nomeLivro, autorLivro, generoLivro);
                    System.out.println("Livro cadastrado com sucesso!");
                    break;
                case 2:
                    System.out.println(biblioteca.getLivros().stream().filter(Livro::isDisponivel).collect(Collectors.toList()));
                    System.out.println("Escolha um livro através do id");
                    int idLivroEmprestar = scanner.nextInt();

                    System.out.println("Insira o seu nome");
                    String nome = scanner.next();

                    System.out.println("Insira o seu email");
                    String email = scanner.next();
                    emprestarLivro(biblioteca, idLivroEmprestar, nome, email);
                    System.out.println("Empréstimo realizado!");
                    break;
                case 3:
                    System.out.println("Insira o seu email");
                    String emailDevolucao = scanner.next();

                    System.out.println(biblioteca.getEmprestimos()
                            .stream()
                            .filter(emprestimo ->
                                    emprestimo.getCliente().getEmail().equalsIgnoreCase(emailDevolucao)).map(Emprestimo::getLivro).collect(Collectors.toList()));
                    System.out.println("Escolha um livro através do id");
                    int isLivroDevolver = scanner.nextInt();

                    devolverLivro(biblioteca, isLivroDevolver);
                    break;
                case 4:
                    listarLivrosDisponiveis(biblioteca);
                    break;
                case 5:
                    listarLivrosEmprestados(biblioteca);
                    break;
                case 6:
                    listarClientes(biblioteca);
                    break;
                case 7:
                    System.out.println("Insira o nome do cliente");
                    String nomeCliente = scanner.next();

                    System.out.println("Insira o email do cliente");
                    String emailCliente = scanner.next();

                    cadastrarNovoCliente(biblioteca, nomeCliente, emailCliente);
                    System.out.println("Cliente cadastrado com sucesso!");
                    break;
                case 8:
                    System.out.println("Insira o email do cliente");
                    String emailEmprestimo = scanner.next();
                    consultarLivrosEmprestadosPorCliente(biblioteca, emailEmprestimo);
                    break;
                case 9:
                    System.out.println("Insira o nome do autor");
                    String nomeAutor = scanner.next();
                    consultarLivrosPorAutor(biblioteca, nomeAutor);
                    break;
                case 10:
                    consultarLivrosAddRecentemente(biblioteca);
                    break;
                case 11:
                    System.out.println("Insira o genero");
                    String genero = scanner.next();
                    consultarLivrosPorGenero(biblioteca, genero);
                    break;
                case 12:
                    sair = true;
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida");
                    break;
            }
        }

        while (!sair);
    }

    private static void consultarLivrosPorGenero(Biblioteca biblioteca, String genero) {
        biblioteca.getLivros().stream().filter(livro -> livro.getGenero().name().equalsIgnoreCase(genero)).forEach(System.out::println);
    }

    private static void consultarLivrosAddRecentemente(Biblioteca biblioteca) {
        biblioteca.getLivros().stream().sorted(Comparator.comparing(Livro::getDataCadastro).reversed()).forEach(System.out::println);
    }

    private static void consultarLivrosPorAutor(Biblioteca biblioteca, String nomeAutor) {
        System.out.println(biblioteca.getLivros().stream().filter(livro -> livro.getAutor().getNome().equalsIgnoreCase(nomeAutor)).collect(Collectors.toList()));
    }

    private static void consultarLivrosEmprestadosPorCliente(Biblioteca biblioteca, String email) {
        System.out.println(biblioteca.getEmprestimos()
                .stream()
                .filter(emprestimo ->
                        emprestimo.getCliente().getEmail().equalsIgnoreCase(email)).map(Emprestimo::getLivro).collect(Collectors.toList()));
    }

    private static void cadastrarNovoCliente(Biblioteca biblioteca, String nomeCliente, String emailCliente) {
        biblioteca.novoCliente(new Cliente(biblioteca.getClientes().size() + 1, nomeCliente, emailCliente));
    }

    private static void listarClientes(Biblioteca biblioteca) {
        biblioteca.getClientes().forEach(System.out::println);
    }

    private static void listarLivrosEmprestados(Biblioteca biblioteca) {
        biblioteca.getLivros().stream().filter(livro -> !livro.isDisponivel()).forEach(System.out::println);
    }

    private static void listarLivrosDisponiveis(Biblioteca biblioteca) {
        biblioteca.getLivros().stream().filter(Livro::isDisponivel).forEach(System.out::println);
    }

    private static void devolverLivro(Biblioteca biblioteca, int idLivroEscolhido) {
        biblioteca.getLivros().stream().filter(livro -> livro.getId() == idLivroEscolhido).findFirst().ifPresent(livro -> {
            livro.alterarDisponibilidade(true);

            Emprestimo emprestimo = biblioteca.getEmprestimos().stream()
                    .filter(e -> e.getLivro().getId() == idLivroEscolhido).findFirst().orElse(null);
            biblioteca.getEmprestimos().remove(emprestimo);
        });
    }

    private static void emprestarLivro(Biblioteca biblioteca, int idLivro, String nome, String email) {
        int id = biblioteca.getClientes().size() + 1;

        Cliente cliente = biblioteca.getClientes().stream()
                .filter(c -> c.getEmail().equals(email)).findFirst().orElse(new Cliente(id, nome, email));

        biblioteca.getLivros().stream().filter(livro -> livro.getId() == idLivro).findFirst().ifPresent(livro -> {
            livro.alterarDisponibilidade(false);

            Emprestimo emprestimo = new Emprestimo();
            emprestimo.setLivro(livro);
            emprestimo.setCliente(cliente);
            emprestimo.setDataEmprestimo(LocalDateTime.now());
            biblioteca.novoEmprestimo(emprestimo);
        });
    }

    private static void cadastrarLivro(Biblioteca biblioteca, String nomeLivro, String autorLivro, String generoLivro) {
        Autor autor = biblioteca.getAutores()
                .stream()
                .filter(a -> a.getNome().equalsIgnoreCase(autorLivro))
                .findFirst()
                .orElse(new Autor(biblioteca.getAutores().size() + 1, autorLivro));

        Genero genero = null;

        for (Genero g : Genero.values()) {
            if (g.name().equalsIgnoreCase(generoLivro)) {
                genero = g;
                break;
            }
        }

        Livro livro = Livro.novoLivro(biblioteca.getLivros().size() + 1, nomeLivro, autor, genero);
        biblioteca.novoLivro(livro);
    }
}