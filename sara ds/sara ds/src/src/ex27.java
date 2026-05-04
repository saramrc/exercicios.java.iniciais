public class ex27 {
    private String nome;
    private double preco;

    public ex27(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setPreco(double preco) {
        if(preco >= 0) {
            this.preco = preco;
        }else{
            System.out.println("Erro: O preço não pode ser negativo.");
        }
    }
    public static void main(String[] args) {
        ex27 produto = new ex27("Cadeira", 150.0);
        System.out.println("Produto criado: " + produto.getNome());
    }
}
