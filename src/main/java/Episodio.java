public class Episodio extends Midia{
    private String titulo;


    public Episodio(String titulo, , int hora, int minuto, int segundo){
        super(titulo, hora, minuto, segundo);
    }

    public String getTitulo() {
        return titulo;
    }

    @Override
    public String toString() {
        return "Episodio{" +
                "titulo='" + titulo + '\'' +
                '}';
    }
}
