import java.util.ArrayList;

public class Podcast{
    private String titulo;
    private ArrayList<Episodio> episodios = new ArrayList<>();

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Podcast(String titulo){
        this.titulo = titulo;
    }

    public void adicionarEpisodio(Episodio episodio){
        episodios.add(episodio);
    }

    public void mostrarEpisodios(){
        int episodio = 1;
        for(Episodio ep : episodios){
            System.out.println("Episodio: " + episodio++);
            System.out.println(ep.getTitulo());
            System.out.println(ep.getDuracao());
            System.out.println(ep.getLikes());
            System.out.println(ep.getReproducoes());
        }
    }

    public String getTitulo() {
        return titulo;
    }
}
