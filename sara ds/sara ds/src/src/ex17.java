public class ex17 {
    public static String boasVindas(String nome) {
    return  "Bem-vindo(a)," + nome + "!";
    }
    public static void main(String[] args) {
        String mensagem = boasVindas("Sara");
        System.out.println(mensagem);
    }
}