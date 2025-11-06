public class Musica extends Midia{
    private String generoMusical;
    private String autor;

    public Musica(String titulo, String autor, String generoMusical){
        super(titulo);
        this.autor = autor;
        this.generoMusical = generoMusical;
    };
}
