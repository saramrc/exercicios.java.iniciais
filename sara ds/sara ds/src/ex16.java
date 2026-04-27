public class ex16 {
    public int multiplicar( int x, int y) {
        return x * y;
    }
    public static void main(String[] args) {
        ex16 mult = new ex16();
        int resutado = mult.multiplicar(4, 5);
        System.out.println("Resultado: " + resutado);
    }
}
