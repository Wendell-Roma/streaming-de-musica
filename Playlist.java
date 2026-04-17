import java.util.ArrayList;

// Entrega CP4

public class Playlist {

    // =========================================================
    // Atributos privados
    // =========================================================
    private String nome;
    private ArrayList<Musica> musicas;

    // =========================================================
    // Construtores
    // =========================================================

    /**
     * Construtor padrão — cria uma playlist com nome genérico.
     * Usa this() para delegar ao construtor parametrizado.
     */
    public Playlist() {
        this("Nova Playlist");
    }

    /**
     * Construtor parametrizado — garante estado válido desde a criação.
     *
     * @param nome nome da playlist (não pode ser nulo ou vazio)
     */
    public Playlist(String nome) {
        setNome(nome);
        this.musicas = new ArrayList<>();
    }

    // =========================================================
    // Getters
    // =========================================================

    public String getNome() {
        return nome;
    }

    public int getTotalMusicas() {
        return musicas.size();
    }

    /** Retorna uma cópia da lista para evitar modificação externa direta */
    public ArrayList<Musica> getMusicas() {
        return new ArrayList<>(musicas);
    }

    // =========================================================
    // Setters com validação
    // =========================================================

    /**
     * Define o nome da playlist.
     * @throws IllegalArgumentException se nulo ou vazio
     */
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome da playlist não pode ser nulo ou vazio.");
        }
        this.nome = nome.trim();
    }

    // =========================================================
    // Métodos de negócio
    // =========================================================

    /**
     * Adiciona uma música à playlist.
     * @throws IllegalArgumentException se a música for nula
     */
    public void adicionarMusica(Musica musica) {
        if (musica == null) {
            throw new IllegalArgumentException("Não é possível adicionar uma música nula à playlist.");
        }
        musicas.add(musica);
        System.out.println("✅ \"" + musica.getTitulo() + "\" adicionada à playlist \"" + nome + "\"!");
    }

    /**
     * Remove uma música pelo índice de exibição (base 1).
     * Valida se o índice é válido antes de remover.
     *
     * @param indice posição da música (começa em 1)
     */
    public void removerMusica(int indice) {
        if (indice < 1 || indice > musicas.size()) {
            System.out.println("❌ Índice inválido! A playlist possui " + musicas.size() + " música(s).");
            return;
        }
        Musica removida = musicas.remove(indice - 1);
        System.out.println("🗑️ \"" + removida.getTitulo() + "\" removida da playlist!");
    }

    /** Lista todas as músicas da playlist com duração formatada */
    public void listarMusicas() {
        System.out.println("\n🎵 Playlist: " + nome + " (" + musicas.size() + " música(s))");
        if (musicas.isEmpty()) {
            System.out.println("  Nenhuma música adicionada ainda.");
            return;
        }
        for (int i = 0; i < musicas.size(); i++) {
            musicas.get(i).exibir(i + 1);
        }
    }

    /** Retorna a soma da duração de todas as músicas em segundos */
    public int getDuracaoTotal() {
        int total = 0;
        for (Musica m : musicas) {
            total += m.getDuracaoSegundos();
        }
        return total;
    }

    @Override
    public String toString() {
        return String.format("Playlist{nome='%s', musicas=%d}", nome, musicas.size());
    }
}