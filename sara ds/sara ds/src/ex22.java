public class ex22 {
    public static double calcularArea(double lado) {
        return lado * lado;
    }
    public static double calcularArea(double base, double altura) {
        return base * altura;
    }
    public static void main(String[] args) {
        double areaQuadrado = calcularArea(4);
        double areaRetangulo = calcularArea(5, 3);

        System.out.println("Área do quadrado: " + areaQuadrado);
        System.out.println("Área do retângulo: " + areaRetangulo);

    }
}
