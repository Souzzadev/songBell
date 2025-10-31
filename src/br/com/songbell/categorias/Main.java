//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Musica musica = new Musica();
        musica.setTitulo("The Fate of Ophelia");
        musica.setArtista("Taylor Swift");
        musica.setAlbum("The Life of a Showgirl");
        musica.setDuracaoEmMinutos(4);
        musica.reproduzir();
        musica.curtir();
        musica.exibirDetalhes();

        System.out.println("--------------------");

        Podcast podcast = new Podcast();
        podcast.setTitulo("Café com Tecnologia");
        podcast.setApresentador("Mariana Souza");
        podcast.setDuracaoEmMinutos(45);
        podcast.reproduzir();
        podcast.reproduzir();
        podcast.exibirDetalhes();
    }
}