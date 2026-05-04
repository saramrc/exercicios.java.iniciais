public class ex30 {
    private double saldo;
    private String titular;

    public ex30(double saldo, String titular) {
        this.saldo = saldo;
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getTitular() {
        return titular;
    }
    public void setTitular(String titular) {
        this.titular = titular;
    }
    public static void main(String[] args) {
        ex30 minhaConta = new ex30(1500.00, "Sara");

        System.out.println("Titular: " + minhaConta.getTitular());
        System.out.println("Saldo Inicial: R$ " + minhaConta.getSaldo());

        minhaConta.setSaldo(2000.00);
        System.out.println("Novo Saldo: R$ " + minhaConta.getSaldo());
    }
}