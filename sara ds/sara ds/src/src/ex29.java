public class ex29 {
    private String tipo;
    private String som;

    public ex29(String tipo, String som) {
        this.tipo = tipo;
        this.som = som;
    }
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public String getSom() {
        return som;
    }
    public static void main(String[] args) {
        ex29 animal1 = new ex29("Cachorro ","au au" );
        ex29 animal2 = new ex29("Gato ","miau miau" );

        System.out.println(("O " + animal1.getTipo() + "faz: " + animal1.getSom()));
        System.out.println(("O " + animal2.getTipo() + "faz: " + animal2.getSom()));

    }

}