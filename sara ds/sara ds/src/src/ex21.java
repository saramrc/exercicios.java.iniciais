public class ex21 {
    public static void exibirNumero(int numero) {
        System.out.println("Inteiro: " +  numero);
    }
    public static void exibirNumero(double numero) {
        System.out.println("Real: " + numero);
    }

    public static void main(String[] args) {
        exibirNumero(10);
        exibirNumero(5.5);
    }
}
