public class Main {

    public static void main(String[] args){

        SistemaBiblioteca sistema = new SistemaBiblioteca();

        Livro livro = new Livro(1,"Dom Casmurro","Machado de Assis",1);
        Aluno aluno = new Aluno(1,"Carlos","3A");

        Emprestimo e = sistema.emprestarLivro(1,livro,aluno);

        System.out.println("Livro emprestado para: " + e.getAluno().getNome());

        e.registrarDevolucao();

        System.out.println("Livro devolvido.");
    }
}