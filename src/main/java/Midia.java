import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public abstract class Midia {
    protected String titulo;
    protected int reproducoes;
    protected int likes;
    private LocalTime duracao;

    public Midia(String titulo, int horaDuracao, int minutoDuracao, int segundoDuracao) {
        this.titulo = titulo;
        this.duracao = LocalTime.of(horaDuracao, minutoDuracao, segundoDuracao);
        this.reproducoes = 0;
        this.likes = 0;
    }

    public Midia(String titulo, int minutoDuracao, int segundoDuracao) {
        this.titulo = titulo;
        this.duracao = LocalTime.of(0, minutoDuracao, segundoDuracao);
        this.reproducoes = 0;
        this.likes = 0;
    }

    public void reproduzir() {
        reproducoes++;
        System.out.println("Reproduzindo: " + titulo);
    }

    public void curtir() {
        likes++;
        System.out.println("Voce curtiu: " + titulo);
    }

    public void descurtir() {
        if (likes > 0) likes--;
        System.out.println("Voce removeu o like de: " + titulo);
    }

    public String getDuracao(){
        if(duracao.getHour() == 0){
            return duracao.format(DateTimeFormatter.ofPattern("mm:ss"));
        }
        return duracao.format(DateTimeFormatter.ofPattern("hh:mm:ss"));
    }

    public int getReproducoes() {
        return reproducoes;
    }

    public int getLikes() {
        return likes;
    }

    public String getTitulo() {
        return titulo;
    }
}
