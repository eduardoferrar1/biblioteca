
package view;

import model.Emprestimo;

import java.util.List;

public class BibliotecaView {

    public void mostrarEmprestimo(Emprestimo e){
        System.out.println("Livro: " + e.getLivro().getTitulo());
        System.out.println("Aluno: " + e.getAluno().getNome());
    }

    public void mostrarLivrosEmprestados(List<Emprestimo> lista){

        System.out.println("Livro emprestado:");

        for(Emprestimo e: lista){
            System.out.println(e.getLivro().getTitulo());
        }
    }
}
