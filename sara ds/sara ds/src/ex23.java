public class ex23 {
    public static void exibirTexto(String texto) {
        System.out.println(texto);
    }
    public static void exibirTexto(String texto, int vezes) {
        for (int i = 0; i < vezes; i++) {
            System.out.println(texto);
        }
    }

    public static void main(String[] args) {
        exibirTexto("Oi!");
        System.out.println("-----");
        exibirTexto("Oi!", 3);
    }
}
