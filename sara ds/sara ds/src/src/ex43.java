abstract class FiguraGeometrica {
    public abstract double area();
}

class Retangulo extends FiguraGeometrica {
    private double base;
    private double altura;

    public Retangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double area() {
        return base * altura;
    }
}

public class ex43 {
    public static void main(String[] args) {
        Retangulo r = new Retangulo(5, 10);

        System.out.println("A área do retângulo é: " + r.area());
    }
}