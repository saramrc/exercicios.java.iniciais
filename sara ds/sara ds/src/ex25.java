public class ex25 {
    public static void exibir(char caractere) {
        System.out.println("Caractere: " + caractere);
    }

    public static void exibir(String texto) {
        System.out.println("Texto: " + texto);
    }

    public static void main(String[] args) {
        exibir('A');
        exibir("Olá!");
    }
}
