

public class Podcasts extends Audio{
    private String apresentador;
    private String descricao;
    private String categoria;
    private int numeroDeEpisodios;
    private int totalReproducoes;


        public String getApresentador() {
        return apresentador;
        }

        public void setApresentador(String apresentador) {
            this.apresentador = apresentador;
        }

        public void exibirDetalhes() {
            System.out.println("Podcast: " + getTitulo());
            System.out.println("Apresentador: " + apresentador);
            System.out.println("Episódio: " + numeroDeEpisodios);
            System.out.println("Descrição: " + descricao);
            System.out.println("Reproduções: " + getTotalReproducoes());

        }
}
