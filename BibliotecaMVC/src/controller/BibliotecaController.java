
package controller;

import model.*;

import java.util.ArrayList;
import java.util.List;

public class BibliotecaController {

    private List<Emprestimo> emprestimos = new ArrayList<>();

    public Emprestimo emprestarLivro(int id, Livro livro, Aluno aluno){

        if(livro.getQuantidadeDisponivel() <= 0){
            throw new IllegalArgumentException("Livro indisponivel");
        }

        livro.diminuirQuantidade();

        Emprestimo e = new Emprestimo(id,livro,aluno);
        emprestimos.add(e);

        return e;
    }

    public List<Emprestimo> livrosEmprestados(){

        List<Emprestimo> lista = new ArrayList<>();

        for(Emprestimo e: emprestimos){
            if(!e.isDevolvido()){
                lista.add(e);
            }
        }

        return lista;
    }
}
