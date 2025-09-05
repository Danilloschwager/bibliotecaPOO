package Service;

import model.Livros;
import model.Usuarios;

import java.util.ArrayList;
import java.util.List;

public class BibliotecaServicos {

    List<Livros> livros = new ArrayList<>();
    List<Usuarios> usuarios = new ArrayList<>();

    public void AddLivro(Livros l){
        livros.add(l);
    }
    public void AddUsuario(Usuarios u){
        usuarios.add(u);
    }
    public boolean RemoveUsuario(String nome){
        return usuarios.removeIf(u ->u.getNome().equalsIgnoreCase(nome));
    }
    public boolean RemoverLivro(String nome){
       return livros.removeIf(l ->l.getNome().equalsIgnoreCase(nome));
    }
    public void ListarUsuarios(){
        if (usuarios.isEmpty()){
            System.out.println("sem usuarios cadastrados.");
        } else {
            for (Usuarios u : usuarios){
                System.out.println(u);
            }
        }
    }
    public void ListarLivros(){
        if (livros.isEmpty()){
            System.out.println("sem livros cadastrados.");
        } else {
            for (Livros l : livros){
                System.out.println(l);
            }
        }
    }
}
