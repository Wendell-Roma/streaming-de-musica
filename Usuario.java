import java.util.ArrayList;

public class Usuario {

    private String nome;
    private ArrayList<Playlist> playlists = new ArrayList<>();

    public Usuario(String nome) {
        this.nome = nome;
    }

    public String getNome() { return nome; }

    // Cria uma nova playlist e adiciona à lista do usuário
    public void criarPlaylist(String nomePlaylist) {
        Playlist novaPlaylist = new Playlist(nomePlaylist);
        playlists.add(novaPlaylist);
        System.out.println("✅ Playlist \"" + nomePlaylist + "\" criada com sucesso!");
    }

    // Lista todas as playlists do usuário
    public void listarPlaylists() {
        System.out.println("\n👤 Playlists de " + nome + ":");
        if (playlists.isEmpty()) {
            System.out.println("   Nenhuma playlist criada ainda.");
            return;
        }
        for (int i = 0; i < playlists.size(); i++) {
            Playlist p = playlists.get(i);
            System.out.printf("  %d. %s (%d música(s))%n", (i + 1), p.getNome(), p.getTotalMusicas());
        }
    }

    // Retorna uma playlist pelo índice (base 1)
    public Playlist getPlaylist(int indice) {
        if (indice < 1 || indice > playlists.size()) {
            System.out.println("❌ Playlist não encontrada!");
            return null;
        }
        return playlists.get(indice - 1);
    }

    public int getTotalPlaylists() {
        return playlists.size();
    }
}
