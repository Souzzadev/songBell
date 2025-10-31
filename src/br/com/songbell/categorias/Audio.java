


public class Audio {

    //atributos

    private String titulo;
    private int duracaoEmMinutos;
    private int totalReproducoes;
    private int curtidas;
    private double avaliacao;
    private int anoLancamento;



    //get e setters


    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getDuracaoEmMinutos() {
        return duracaoEmMinutos;
    }

    public void setDuracaoEmMinutos(int duracaoEmMinutos) {
        this.duracaoEmMinutos = duracaoEmMinutos;
    }

    public int getTotalReproducoes() {
        return totalReproducoes;
    }

    public void setTotalReproducoes(int totalReproducoes) {
        this.totalReproducoes = totalReproducoes;
    }

    public int getCurtidas() {
        return curtidas;
    }

    public void setCurtidas(int curtidas) {
        this.curtidas = curtidas;
    }

    public double getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(double avaliacao) {
        this.avaliacao = avaliacao;
    }

    public int getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(int anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    // metodos

    public void reproduzir(){
        totalReproducoes++;
        System.out.println("Reproduzindo: " + titulo);
    }

    public void curtir() {
        curtidas++;
        System.out.println("Você curtiu " + titulo + " !");
    }

    public void avaliar(double nota) {
        somaDasNotas += nota;
        totalAvaliacoes++;
        avaliacao = somaDasNotas / totalAvaliacoes; // Cálculo da média acumulada!
        System.out.println("avaliação de " + titulo + ": " + avaliacao);
    }
}
