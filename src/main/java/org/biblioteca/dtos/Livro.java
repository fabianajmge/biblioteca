package org.biblioteca.dtos;

import java.time.LocalDateTime;

public class Livro {
    private Integer id;
    private String titulo;
    private Autor autor;
    private boolean disponivel;
    private LocalDateTime dataCadastro;
    private LocalDateTime dataAtualizacao;
    private Genero genero;

    public Livro() {
    }

    public Livro(Integer id, String titulo, Autor autor, boolean disponivel, LocalDateTime dataCadastro, LocalDateTime dataAtualizacao, Genero genero) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = disponivel;
        this.dataCadastro = dataCadastro;
        this.dataAtualizacao = dataAtualizacao;
        this.genero = genero;
    }

    public static Livro novoLivro(Integer id, String titulo, Autor autor, Genero genero) {
        return new Livro(id, titulo, autor, true, LocalDateTime.now(), null, genero);
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    public void setDataAtualizacao(LocalDateTime dataAtualizacao) {
        this.dataAtualizacao = dataAtualizacao;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    @Override
    public String toString() {
        return "Livro " +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", autor=" + autor.getNome() +
                ", genero=" + genero.toString().toLowerCase() +
                ", disponivel=" + disponivel +
                ", dataCadastro=" + dataCadastro +
                ", dataAtualizacao=" + dataAtualizacao +
                '\n';
    }

    public void alterarDisponibilidade(boolean disponibilidade) {
        this.disponivel = disponibilidade;
        this.dataAtualizacao = LocalDateTime.now();
    }
}
