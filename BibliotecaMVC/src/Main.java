import controller.BibliotecaController;
import model.*;
import view.BibliotecaView;

public class Main {

    public static void main(String[] args){

        BibliotecaController controller = new BibliotecaController();
        BibliotecaView view = new BibliotecaView();

        Livro livro = new Livro(1,"harry potter e a pedra filosofal","J.K rowling",1);
        Aluno aluno = new Aluno(1,"eduardo","3b");

        Emprestimo e = controller.emprestarLivro(1,livro,aluno);

        view.mostrarEmprestimo(e);

        view.mostrarLivrosEmprestados(controller.livrosEmprestados());
    }
}
