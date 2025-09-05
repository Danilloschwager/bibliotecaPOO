package model;

public class Usuarios {
    String nome;
    String email;

    public Usuarios(String nome, String email){
        this.email = email;
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    public String toString(){
        return nome + " - " + email;
    }
}
