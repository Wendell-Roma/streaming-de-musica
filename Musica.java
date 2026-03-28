public class Musica {

    private String titulo;
    private String artista;
    private int duracao; // em segundos
    private String genero;

    public Musica(String titulo, String artista, int duracao, String genero) {
        this.titulo = titulo;
        this.artista = artista;
        this.duracao = duracao;
        this.genero = genero;
    }

    // Getters
    public String getTitulo()  { return titulo; }
    public String getArtista() { return artista; }
    public int getDuracao()    { return duracao; }
    public String getGenero()  { return genero; }

    // Converte segundos para MM:SS
    public String getDuracaoFormatada() {
        return String.format("%d:%02d", duracao / 60, duracao % 60);
    }

    // Busca case-insensitive no título
    public boolean contemTitulo(String busca) {
        return titulo.toLowerCase().contains(busca.toLowerCase());
    }

    // Busca case-insensitive no artista
    public boolean contemArtista(String busca) {
        return artista.toLowerCase().contains(busca.toLowerCase());
    }

    // Exibe os dados da música formatados
    public void exibir(int numero) {
        System.out.printf("%d. %s | %s | %s | %s%n",
                numero, titulo, artista, getDuracaoFormatada(), genero);
    }
}
