import java.util.ArrayList;

// Entrega CP4

public class Usuario {

    // =========================================================
    // Atributos protected — visíveis nas subclasses
    // =========================================================
    protected String nome;
    protected String email;
    protected ArrayList<Playlist> playlists;
    protected ArrayList<Musica> historicoReproducao;

    // =========================================================
    // Construtor
    // =========================================================

    /**
     * Construtor parametrizado.
     * Chamado pelas subclasses via super(nome, email).
     */
    public Usuario(String nome, String email) {
        setNome(nome);
        setEmail(email);
        this.playlists = new ArrayList<>();
        this.historicoReproducao = new ArrayList<>();
    }

    // =========================================================
    // Métodos principais
    // =========================================================

    /**
     * Reproduz uma música adicionando-a ao histórico.
     * Pode ser sobrescrito pelas subclasses (@Override).
     */
    public void reproduzirMusica(Musica musica) {
        if (musica == null) {
            System.out.println("❌ Música inválida!");
            return;
        }
        System.out.println("🎵 Reproduzindo: " + musica.getTitulo() + " - " + musica.getArtista());
        historicoReproducao.add(musica);
    }

    /** Exibe o histórico de reproduções do usuário */
    public void exibirHistorico() {
        System.out.println("\n--- HISTÓRICO DE REPRODUÇÃO de " + nome + " ---");
        if (historicoReproducao.isEmpty()) {
            System.out.println("  Nenhuma música reproduzida ainda.");
            return;
        }
        for (int i = 0; i < historicoReproducao.size(); i++) {
            historicoReproducao.get(i).exibir(i + 1);
        }
    }

    /** Cria uma playlist — sobrescrito nas subclasses para aplicar regras específicas */
    public void criarPlaylist(String nome) {
        Playlist nova = new Playlist(nome);
        playlists.add(nova);
        System.out.println("✅ Playlist \"" + nome + "\" criada com sucesso!");
    }

    /** Lista todas as playlists do usuário */
    public void listarPlaylists() {
        System.out.println("\n📂 Playlists de " + nome + ":");
        if (playlists.isEmpty()) {
            System.out.println("  Nenhuma playlist criada ainda.");
            return;
        }
        for (int i = 0; i < playlists.size(); i++) {
            Playlist p = playlists.get(i);
            System.out.printf("  %d. %s (%d música(s))%n", i + 1, p.getNome(), p.getTotalMusicas());
        }
    }

    /** Retorna uma playlist pelo índice de exibição (base 1) */
    public Playlist getPlaylist(int indice) {
        if (indice < 1 || indice > playlists.size()) {
            System.out.println("❌ Playlist inválida!");
            return null;
        }
        return playlists.get(indice - 1);
    }

    public int getTotalPlaylists() {
        return playlists.size();
    }

    // =========================================================
    // Getters e Setters
    // =========================================================

    public String getNome() { return nome; }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio.");
        }
        this.nome = nome.trim();
    }

    public String getEmail() { return email; }

    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email não pode ser vazio.");
        }
        this.email = email.trim();
    }

    @Override
    public String toString() {
        return String.format("Usuario{nome='%s', email='%s'}", nome, email);
    }
}