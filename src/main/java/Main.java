public class Main {
    public static void main(String[] args) {
        // musica
        Musica musica1 = new Musica("Creep", "Radiohead", "Rock", 5, 55);
        musica1.reproduzir();
        musica1.curtir();
        musica1.curtir();
        musica1.descurtir();
        System.out.println(musica1.getTitulo() + " - " + musica1.getAutor());
        System.out.println("Gênero: " + musica1.getGeneroMusical());
        System.out.println("Duração: " + musica1.getDuracao());
        System.out.println("Likes: " + musica1.getLikes());
        System.out.println("Reproduções: " + musica1.getReproducoes());

        System.out.println("-------------------------");
        // video
        Video video1 = new Video("Herança em Java", "Codando Gatinho", "1080p",  50, 45);
        video1.reproduzir();
        video1.curtir();
        video1.mudarResolucao("4K");
        System.out.println("\nTitulo: " +video1.getTitulo());
        System.out.println("Canal: " + video1.getCanal());
        System.out.println("Resolução: " + video1.getResolucao());
        System.out.println("Duração: " + video1.getDuracao());
        System.out.println("Likes: " + video1.getLikes());
        System.out.println("Reproduções: " + video1.getReproducoes());

        System.out.println("-------------------------");

        // podcast
        Podcast podcast = new Podcast("TechCast");
        Episodio ep1 = new Episodio("Blablabla", 0, 30, 20);
        Episodio ep2 = new Episodio("Programação em Java", 0, 28, 10);
        Episodio ep3 = new Episodio("Composição em Java", 59, 40);

        ep1.reproduzir();
        ep1.curtir();
        ep2.reproduzir();

        podcast.adicionarEpisodio(ep2);
        podcast.adicionarEpisodio(ep1);
        podcast.adicionarEpisodio(ep3);

        ep2.curtir();

        System.out.println("\nPodcast: " + podcast.getTitulo());
        System.out.println("Episódios disponíveis:");
        podcast.mostrarEpisodios();

        System.out.println("-------------------------");
    }
}
