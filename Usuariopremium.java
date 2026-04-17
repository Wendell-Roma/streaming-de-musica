import java.util.ArrayList;

// Entrega CP4
public class UsuarioPremium extends Usuario {

    // =========================================================
    // Atributos privados — específicos da conta Premium
    // =========================================================
    private String plano; // Mensal, Anual, Familiar
    private ArrayList<Musica> musicasBaixadas;

    // =========================================================
    // Construtores — sobrecarga
    // =========================================================

    /**
     * Construtor padrão Premium — plano Mensal por padrão.
     * Usa this() para delegar ao construtor completo.
     *
     * @param nome  nome do usuário
     * @param email email do usuário
     */
    public UsuarioPremium(String nome, String email) {
        this(nome, email, "Mensal");
    }

    /**
     * Construtor completo de UsuarioPremium.
     * Chama super() para inicializar os atributos da superclasse.
     *
     * @param nome  nome do usuário
     * @param email email do usuário
     * @param plano tipo de plano (Mensal, Anual, Familiar)
     */
    public UsuarioPremium(String nome, String email, String plano) {
        super(nome, email); // inicializa nome, email, playlists e histórico
        setPlano(plano);
        this.musicasBaixadas = new ArrayList<>();
    }

    // =========================================================
    // Sobrescrita de métodos (@Override)
    // =========================================================

    /**
     * Reproduz uma música em alta qualidade (sem anúncios).
     * Sobrescreve o método da superclasse para alterar a mensagem de exibição
     * e adicionar ao histórico via acesso direto ao atributo protected.
     */
    @Override
    public void reproduzirMusica(Musica musica) {
        if (musica == null) {
            System.out.println("❌ Música inválida!");
            return;
        }
        System.out.println("🎵✨ Reproduzindo em ALTA QUALIDADE: "
            + musica.getTitulo() + " - " + musica.getArtista());
        historicoReproducao.add(musica); // acesso direto ao protected da superclasse
    }

    /**
     * Criação de playlist ilimitada — herda o comportamento base sem restrições.
     * Chama diretamente super.criarPlaylist() explicitando que não há limite.
     */
    @Override
    public void criarPlaylist(String nome) {
        super.criarPlaylist(nome); // sem restrição de quantidade
    }

    // =========================================================
    // Métodos específicos de UsuarioPremium
    // =========================================================

    /**
     * Baixa uma música para uso offline.
     * Verifica se já foi baixada antes de adicionar.
     *
     * @param musica música a ser baixada
     */
    public void baixarMusica(Musica musica) {
        if (musica == null) {
            System.out.println("❌ Música inválida!");
            return;
        }
        // Verifica duplicata pelo título + artista
        for (Musica m : musicasBaixadas) {
            if (m.getTitulo().equals(musica.getTitulo())
                    && m.getArtista().equals(musica.getArtista())) {
                System.out.println("ℹ️ \"" + musica.getTitulo() + "\" já está baixada!");
                return;
            }
        }
        musicasBaixadas.add(musica);
        System.out.println("⬇️  Música baixada: " + musica.getTitulo() + " - " + musica.getArtista());
    }

    /** Lista todas as músicas baixadas pelo usuário Premium */
    public void listarMusicasBaixadas() {
        System.out.println("\n--- MÚSICAS BAIXADAS por " + nome + " ---");
        if (musicasBaixadas.isEmpty()) {
            System.out.println("  Nenhuma música baixada ainda.");
            return;
        }
        for (int i = 0; i < musicasBaixadas.size(); i++) {
            musicasBaixadas.get(i).exibir(i + 1);
        }
    }

    // =========================================================
    // Getters e Setters
    // =========================================================

    public String getPlano() { return plano; }

    public void setPlano(String plano) {
        if (plano == null || plano.trim().isEmpty()) {
            throw new IllegalArgumentException("Plano não pode ser vazio.");
        }
        String[] planosValidos = {"Mensal", "Anual", "Familiar"};
        for (String p : planosValidos) {
            if (p.equalsIgnoreCase(plano.trim())) {
                this.plano = p;
                return;
            }
        }
        throw new IllegalArgumentException("Plano inválido. Use: Mensal, Anual ou Familiar.");
    }

    public int getTotalBaixadas() { return musicasBaixadas.size(); }

    @Override
    public String toString() {
        return String.format("UsuarioPremium{nome='%s', email='%s', plano='%s', baixadas=%d}",
            nome, email, plano, musicasBaixadas.size());
    }
}