public class Musica extends Midia {
    private String generoMusical;
    private String autor;

    public Musica(String titulo, String autor, String generoMusical, int minutoDuracao, int segundoDuracao) {
        super(titulo, minutoDuracao, segundoDuracao); // chamada correta
        this.autor = autor;
        this.generoMusical = generoMusical;
    }

    public String getGeneroMusical() {
        return generoMusical;
    }

    public String getAutor() {
        return autor;
    }
}
