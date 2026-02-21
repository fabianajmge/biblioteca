package org.biblioteca.dtos;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Biblioteca {
    private List<Livro> livros = new ArrayList<>();
    private List<Autor> autores = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();

    private List<Cliente> clientes = new ArrayList<>();

    public List<Livro> getLivros() {
        return livros;
    }

    public void adicionarLivros() {
        Livro livro = new Livro(1, "Livro 1", getAutores().get(0), true, LocalDateTime.now(), null, Genero.ROMANCE);
        Livro livro2 = new Livro(2, "Livro 2", getAutores().get(1), true, LocalDateTime.now(), null, Genero.AVENTURA);
        Livro livro3 = new Livro(3, "Livro 3", getAutores().get(0), true, LocalDateTime.now(), null, Genero.FICCAO);
        Livro livro4 = new Livro(4, "Livro 4", getAutores().get(1), true, LocalDateTime.now(), null, Genero.AVENTURA);
        Livro livro5 = new Livro(5, "Livro 5", getAutores().get(2), false, LocalDateTime.now(), null, Genero.TERROR);
        this.livros.addAll(Arrays.asList(livro, livro2, livro3, livro4, livro5));
    }

    public List<Autor> getAutores() {
        return autores;
    }

    public void adicionarAutores() {
        Autor autor = new Autor(1, "Autor 1");
        Autor autor2 = new Autor(2, "Autor 2");
        Autor autor3 = new Autor(3, "Autor 3");
        Autor autor4 = new Autor(4, "Autor 4");
        Autor autor5 = new Autor(5, "Autor 5");
        this.autores.addAll(Arrays.asList(autor, autor2, autor3, autor4, autor5));
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public void adicionarClientes() {
        Cliente cliente = new Cliente(1, "Cliente 1", "email1");
        Cliente cliente2 = new Cliente(2, "Cliente 2", "email2");
        Cliente cliente3 = new Cliente(3, "Cliente 3", "email3");
        Cliente cliente4 = new Cliente(4, "Cliente 4", "email4");
        Cliente cliente5 = new Cliente(5, "Cliente 5", "email5");
        this.clientes.addAll(Arrays.asList(cliente, cliente2, cliente3, cliente4, cliente5));
    }

    public List<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    public void novoEmprestimo(Emprestimo emprestimo) {
        this.emprestimos.add(emprestimo);
    }

    public void novoLivro(Livro livro) {
        this.livros.add(livro);
    }

    public void novoCliente(Cliente cliente) {
        this.clientes.add(cliente);
    }
}
