/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelos;

public class Livros {
    private String titulo;
    private String autor;
    private String editora;
    private String exemplar;
    private int edicao;
    private int anoPublicacao;
    private String areaAdiv;

    // Construtor
    public Livros(String titulo, String autor, String editora, String exemplar, int edicao, int anoPublicacao, String areaAdiv) {
        this.titulo = titulo;
        this.autor = autor;
        this.editora = editora;
        this.exemplar = exemplar;
        this.edicao = edicao;
        this.anoPublicacao = anoPublicacao;
        this.areaAdiv = areaAdiv;
    }

    // Getters e Setters
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public String getExemplar() {
        return exemplar;
    }

    public void setExemplar(String exemplar) {
        this.exemplar = exemplar;
    }

    public int getEdicao() {
        return edicao;
    }

    public void setEdicao(int edicao) {
        this.edicao = edicao;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public String getAreaAdiv() {
        return areaAdiv;
    }

    public void setAreaAdiv(String areaAdiv) {
        this.areaAdiv = areaAdiv;
    }

    @Override
    public String toString() {
        return "Livros{" +
                "titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", editora='" + editora + '\'' +
                ", exemplar='" + exemplar + '\'' +
                ", edicao=" + edicao +
                ", anoPublicacao=" + anoPublicacao +
                ", areaAdiv='" + areaAdiv + '\'' +
                '}';
    }
}




