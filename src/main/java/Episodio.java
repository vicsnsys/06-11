public class Episodio extends Midia {

    public Episodio(String titulo, int hora, int minuto, int segundo) {
        super(titulo, hora, minuto, segundo);
    }

    @Override
    public String toString() {
        return "Episodio{" +
                "titulo='" + getTitulo() + '\'' +
                '}';
    }
}
