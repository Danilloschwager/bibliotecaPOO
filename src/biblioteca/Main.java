package biblioteca;

import Service.BibliotecaServicos;
import model.Usuarios;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BibliotecaServicos service = new BibliotecaServicos();

        while (true){
            System.out.println("""
                    1 - cadastrar usuarios
                    2 - cadastrar livros
                    3 - listar usuarios
                    4 - listar livros
                    5 - deletar usuario
                    6 - deletar livro
                    0 - sair""");

            System.out.println("escolha: ");
            int opcao = Integer.parseInt(sc.nextLine());

            switch (opcao){
                case 1 -> {
                    System.out.println("digite seu nome: ");
                    String adcNome = sc.nextLine();

                    System.out.println("digite o email: ");
                    String adcEmail = sc.nextLine();

                    service.AddUsuario(new Usuarios(adcNome, adcEmail));
                }
                case 2 -> {
                    System.out.println("digite o livro:");
                    String adcLivro = sc.nextLine();

                    System.out.println("digite o nome do autor: ");
                    String adcAutor = sc.nextLine();

                    service.AddUsuario(new Usuarios(adcAutor, adcLivro));
                }
                case 3 -> {
                    service.ListarUsuarios();
                }
                case 4 -> {
                    service.ListarLivros();
                }
                case 5 -> {
                    System.out.println("digite o nome do usuario que deseja deletar: ");
                    String deleteUsuario = sc.nextLine();

                    boolean delete = service.RemoveUsuario(deleteUsuario);
                    if (delete){
                        System.out.println("usuario deletado");
                    } else {
                        System.out.println("usuario nao encontrado");
                    }
                }
                case 6 -> {
                    System.out.println("digite o titulo do livro que deseja remover: ");
                    String removerLivro = sc.nextLine();

                    boolean delete = service.RemoverLivro(removerLivro);
                    if (delete){
                        System.out.println("livro deletado");
                    } else {
                        System.out.println("livro nao encontrado");
                    }
                }
                case 0 -> {
                    System.out.println("adeus");
                    return;
                }
                default -> System.out.println("opcao invalida");
            }
        }
    }
}
