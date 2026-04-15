public class Aluno {

    private int id;
    private String nome;
    private String turma;

    public Aluno(int id, String nome, String turma){
        this.id = id;
        this.nome = nome;
        this.turma = turma;
    }

    public String getNome(){
        return nome;
    }
}
