public class Video extends Midia {
    private String canal;
    private String resolucao;

    public Video(String titulo, String canal, String resolucao, int hora, int minuto, int segundo) {
        super(titulo, hora, minuto, segundo);
        this.canal = canal;
        this.resolucao = resolucao;
    }

    public Video(String titulo, String canal, String resolucao, int minuto, int segundo) {
        super(titulo, minuto, segundo);
        this.canal = canal;
        this.resolucao = resolucao;
    }


    public void mudarResolucao(String novaResolucao) {
        this.resolucao = novaResolucao;
        System.out.println("Resolução alterada para: " + novaResolucao);
    }

    public String getCanal() {
        return canal;
    }

    public String getResolucao() {
        return resolucao;
    }

    @Override
    public String toString() {
        return "Vídeo{" +
                "título='" + getTitulo() + '\'' +
                ", canal='" + canal + '\'' +
                ", resolução='" + resolucao + '\'' +
                ", duração=" + getDuracao() +
                ", likes=" + getLikes() +
                ", reproduções=" + getReproducoes() +
                '}';
    }
}
