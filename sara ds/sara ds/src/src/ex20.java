public class ex20 {
    public static boolean maiorDeIdade(int idade) {
        if (idade >=18) {
            return true;
        }else {
            return false;
        }
    }
    public static void main(String[] args) {
        boolean resultado = maiorDeIdade(20);

        System.out.println("É maior de idade? " + resultado);

        System.out.println("É maior de idade? " + maiorDeIdade(15));
    }
    }