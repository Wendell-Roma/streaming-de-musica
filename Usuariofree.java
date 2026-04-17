//Entrega CP4

public class UsuarioFree extends Usuario {

    // =========================================================
    // Atributos privados — específicos da conta Free
    // =========================================================
    private static final int MAX_PLAYLISTS = 3;
    private int contadorReproducoes;

    // =========================================================
    // Construtor
    // =========================================================

    /**
     * Construtor de UsuarioFree.
     * Chama super() para inicializar os atributos da superclasse.
     *
     * @param nome  nome do usuário
     * @param email email do usuário
     */
    public UsuarioFree(String nome, String email) {
        super(nome, email); // inicializa nome, email, playlists e histórico
        this.contadorReproducoes = 0;
    }

    // =========================================================
    // Sobrescrita de métodos (@Override)
    // =========================================================

    /**
     * Reproduz uma música com as regras do plano Free:
     * incrementa o contador e exibe anúncio a cada 3 músicas.
     * Chama super.reproduzirMusica() para reutilizar o comportamento base.
     */
    @Override
    public void reproduzirMusica(Musica musica) {
        contadorReproducoes++;

        // Exibe anúncio a cada 3 reproduções
        if (contadorReproducoes % 3 == 0) {
            exibirAnuncio();
        }

        // Delega a lógica base (print + histórico) à superclasse
        super.reproduzirMusica(musica);
    }

    /**
     * Cria uma playlist respeitando o limite de 3 para usuários Free.
     * Sobrescreve o método da superclasse.
     */
    @Override
    public void criarPlaylist(String nome) {
        if (playlists.size() >= MAX_PLAYLISTS) {
            System.out.println("❌ Limite de " + MAX_PLAYLISTS + " playlists atingido!");
            System.out.println("💎 Faça upgrade para Premium e tenha playlists ilimitadas!");
            return;
        }
        // Reutiliza a lógica de criação da superclasse
        super.criarPlaylist(nome);
    }

    // =========================================================
    // Métodos específicos de UsuarioFree
    // =========================================================

    /** Exibe o anúncio periódico da conta Free */
    private void exibirAnuncio() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("📢 ANÚNCIO: Assine Premium e ouça sem interrupções!");
        System.out.println("💎 Planos a partir de R$ 19,90/mês");
        System.out.println("=".repeat(50) + "\n");
    }

    /** Exibe informação sobre upgrade para Premium */
    public void exibirUpgrade() {
        System.out.println("\n💎 UPGRADE PARA PREMIUM");
        System.out.println("  Playlists ilimitadas | Sem anúncios | Downloads | Alta qualidade");
        System.out.println("  Planos: Mensal (R$ 19,90) | Anual (R$ 199,00) | Familiar (R$ 29,90)");
    }

    // =========================================================
    // Getters
    // =========================================================

    public int getContadorReproducoes() { return contadorReproducoes; }

    public int getLimitePlaylists() { return MAX_PLAYLISTS; }

    @Override
    public String toString() {
        return String.format("UsuarioFree{nome='%s', email='%s', reproducoes=%d}",
            nome, email, contadorReproducoes);
    }
}