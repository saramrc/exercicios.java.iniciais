public class ex35 {
    public static boolean ehPar(int numero) {
        return numero % 2 == 0;
    }
    public static void main(String[] args) {
        int meuNumero = 8;

        if (ehPar(meuNumero)) {
            System.out.println(meuNumero + " é par! ");
        } else {
            System.out.println(meuNumero + " é ímpar!");
        }
    }
}
