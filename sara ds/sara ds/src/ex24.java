public class ex24 {
    public static int soma(int a, int b) {
        return a + b;
    }

    public static int soma(int a, int b, int c) {
        return a + b + c;
    }

    public static int soma(int a, int b, int c, int d) {
        return a + b + c + d;
    }

    public static void main(String[] args) {
        System.out.println(soma(2,3));
        System.out.println(soma(2, 3, 4));
        System.out.println(soma(2, 3, 4, 5));
    }
}
