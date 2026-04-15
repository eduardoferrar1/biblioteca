import java.time.LocalDate;

public class Emprestimo {

    private int id;
    private Livro livro;
    private Aluno aluno;
    private LocalDate dataEmprestimo;
    private boolean devolvido;

    public Emprestimo(int id, Livro livro, Aluno aluno) {
        this.id = id;
        this.livro = livro;
        this.aluno = aluno;
        this.dataEmprestimo = LocalDate.now();
        this.devolvido = false;
    }

    public void registrarDevolucao(){
        devolvido = true;
        livro.aumentarQuantidade();
    }

    public boolean isDevolvido(){
        return devolvido;
    }

    public Livro getLivro(){
        return livro;
    }

    public Aluno getAluno(){
        return aluno;
    }
}