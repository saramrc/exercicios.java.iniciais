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
    public double setNome(String nome) {
        this.nome = nome;
    }
    public void setPreco(double preco) {
        if(preco >= 0) {
            this.preco = preco;
        }else{
            System.out.println("Erro: O preço não pode ser negativo.");
        }
    }
}
