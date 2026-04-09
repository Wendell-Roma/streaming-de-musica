import java.util.ArrayList;

public class Usuario {

    // =========================================================
    // Atributos privados
    // =========================================================
    private String nome;
    private ArrayList<Playlist> playlists;

    // =========================================================
    // Construtores
    // =========================================================

    /**
     * Construtor padrão — cria usuário com nome genérico.
     * Usa this() para delegar ao construtor parametrizado.
     */
    public Usuario() {
        this("Usuário Anônimo");
    }

    /**
     * Construtor parametrizado — garante estado válido desde a criação.
     *
     * @param nome nome do usuário (não pode ser nulo ou vazio)
     */
    public Usuario(String nome) {
        setNome(nome);
        this.playlists = new ArrayList<>();
    }

    // =========================================================
    // Getters
    // =========================================================

    public String getNome() {
        return nome;
    }

    public int getTotalPlaylists() {
        return playlists.size();
    }

    // =========================================================
    // Setters com validação
    // =========================================================

    /**
     * Define o nome do usuário.
     * @throws IllegalArgumentException se nulo ou vazio
     */
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do usuário não pode ser nulo ou vazio.");
        }
        this.nome = nome.trim();
    }

    // =========================================================
    // Métodos de negócio
    // =========================================================

    /**
     * Adiciona uma playlist à conta do usuário.
     * @throws IllegalArgumentException se a playlist for nula
     */
    public void adicionarPlaylist(Playlist playlist) {
        if (playlist == null) {
            throw new IllegalArgumentException("Não é possível adicionar uma playlist nula.");
        }
        playlists.add(playlist);
        System.out.println("📋 Playlist \"" + playlist.getNome() + "\" adicionada à conta de " + nome + "!");
    }

    /** Cria e adiciona uma nova playlist com o nome informado */
    public void criarPlaylist(String nome) {
        Playlist nova = new Playlist(nome); // validação já ocorre no construtor de Playlist
        playlists.add(nova);
        System.out.println("📋 Playlist \"" + nome + "\" criada com sucesso!");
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

    /**
     * Retorna a playlist pelo índice de exibição (base 1).
     *
     * @param indice posição da playlist (começa em 1)
     * @return Playlist encontrada, ou null se índice inválido
     */
    public Playlist getPlaylist(int indice) {
        if (indice < 1 || indice > playlists.size()) {
            System.out.println("❌ Playlist inválida!");
            return null;
        }
        return playlists.get(indice - 1);
    }

    @Override
    public String toString() {
        return String.format("Usuario{nome='%s', playlists=%d}", nome, playlists.size());
    }
}