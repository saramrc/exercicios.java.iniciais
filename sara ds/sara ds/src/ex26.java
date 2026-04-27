public class ex26 {

    private String nome;
    private int idade;

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        if (idade >= 0) {
            this.idade = idade;
        }else {
            System.out.println("Idade invalida! ");
        }
    }
    public static void main(String[] args) {
        ex26 p1 = new ex26();
    p1.setNome("Sara");
    p1.setIdade(16);

    System.out.println("Nome da pessoa: " + p1.getNome());
    System.out.println("Idade da pessoa: " + p1.getIdade());

    }
}
