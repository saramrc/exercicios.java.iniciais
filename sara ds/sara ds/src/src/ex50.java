class Saudacao {
    public void dizerOla(String nome) {
        System.out.println("Olá, " + nome + "! O objeto foi instanciado com sucesso.");
    }
}
    public class ex50 {
        public static void main(String[] args) {
            Saudacao minnhaSaudacao = new Saudacao();
            minnhaSaudacao.dizerOla("Dev");
        }
    }
