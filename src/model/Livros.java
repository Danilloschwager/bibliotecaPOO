package model;

public class Livros {
    String nome;
    String autor;

    public Livros(String nome, String autor){
        this.autor = autor;
        this.nome = nome;
    }
    public String getNome(){
        return nome;
    }
    public void setNome(){
        this.nome = nome;
    }
    public String getAutor(){
        return autor;
    }

    public void setAutor() {
        this.autor = autor;
    }
    public String toString(){
        return nome + " - " + autor;
    }
}
