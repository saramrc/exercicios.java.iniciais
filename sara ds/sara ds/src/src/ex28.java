public class ex28 {
    private String titulo;
    private String autor;

    public ex28(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }
    public String getTitulo() {
        return titulo;
    }

    public  void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getAutor() {
        return autor;
    }
    public void setAutor() {
        this.autor = autor;
    }
    public static void main(String[] args) {
        ex28 meuLivro = new ex28("Dom Casmurro", "Machado de Assis");

        System.out.println("Titulo: " + meuLivro.getTitulo());
        System.out.println("Autor: " + meuLivro.getAutor());

    }
}
