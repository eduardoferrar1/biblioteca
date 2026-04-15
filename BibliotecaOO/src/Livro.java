public class Livro {

    private int id;
    private String titulo;
    private String autor;
    private int quantidadeDisponivel;

    public Livro(int id, String titulo, String autor, int quantidadeDisponivel) {

        if(titulo == null || titulo.trim().isEmpty()){
            throw new IllegalArgumentException("Titulo nao pode ser vazio");
        }

        if(quantidadeDisponivel < 0){
            throw new IllegalArgumentException("Quantidade negativa");
        }

        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.quantidadeDisponivel = quantidadeDisponivel;
    }

    public void diminuirQuantidade(){
        if(quantidadeDisponivel <= 0){
            throw new IllegalStateException("Livro indisponivel");
        }
        quantidadeDisponivel--;
    }

    public void aumentarQuantidade(){
        quantidadeDisponivel++;
    }

    public int getQuantidadeDisponivel(){
        return quantidadeDisponivel;
    }

    public String getTitulo(){
        return titulo;
    }
}