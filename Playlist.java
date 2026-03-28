import java.util.ArrayList;

public class Playlist {

    private String nome;
    private ArrayList<Musica> musicas = new ArrayList<>();

    public Playlist(String nome) {
        this.nome = nome;
    }

    public String getNome() { return nome; }

    // Adiciona uma música à playlist
    public void adicionarMusica(Musica musica) {
        musicas.add(musica);
        System.out.println("✅ \"" + musica.getTitulo() + "\" adicionada à playlist \"" + nome + "\"!");
    }

    // Remove uma música pelo índice (base 1 para o usuário)
    public void removerMusica(int indice) {
        if (indice < 1 || indice > musicas.size()) {
            System.out.println("❌ Índice inválido!");
            return;
        }
        Musica removida = musicas.remove(indice - 1);
        System.out.println("🗑️ \"" + removida.getTitulo() + "\" removida da playlist!");
    }

    // Lista todas as músicas da playlist
    public void listarMusicas() {
        System.out.println("\n🎵 Playlist: " + nome + " (" + musicas.size() + " música(s))");
        if (musicas.isEmpty()) {
            System.out.println("   Nenhuma música adicionada ainda.");
            return;
        }
        for (int i = 0; i < musicas.size(); i++) {
            musicas.get(i).exibir(i + 1);
        }
    }

    // Duração total de todas as músicas
    public int getDuracaoTotal() {
        int total = 0;
        for (Musica m : musicas) {
            total += m.getDuracao();
        }
        return total;
    }

    public int getTotalMusicas() {
        return musicas.size();
    }

    public ArrayList<Musica> getMusicas() {
        return musicas;
    }
}
