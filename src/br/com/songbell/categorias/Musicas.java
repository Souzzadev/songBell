public class Musicas extends Audio {

    //atributos
    private String genero;
    private String artista;
    private String album;

    //metodos
    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public void exibirDetalhes() {
        System.out.println("==== Detalhes: ====");
        System.out.println("Música: " + getTitulo());
        System.out.println("Artista: " + artista);
        System.out.println("Genêro: " + genero );
        System.out.println("Album: " + album);
        System.out.println("Reproduções: " + getTotalReproducoes());
    }
}
