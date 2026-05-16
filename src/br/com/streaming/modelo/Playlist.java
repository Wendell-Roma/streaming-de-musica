package br.com.streaming.modelo;

// Entrega CP6

import br.com.streaming.util.FormatadorTempo;
import java.util.ArrayList;

/**
 * Classe Playlist — colecao de musicas reproduzivel.
 *
 * Herda de ItemReproducao (classe abstrata) e implementa
 * Reproduzivel atraves da superclasse.
 *
 * Conceitos de POO aplicados:
 * - Encapsulamento: atributos protected para subclasses, private para internos
 * - Heranca: estende ItemReproducao
 * - Polimorfismo: sobrescreve reproduzir() e getDuracaoTotal()
 */
public class Playlist extends ItemReproducao {

    // =========================================================
    // Atributos protected — acessiveis em PlaylistAutomatica
    // =========================================================
    protected ArrayList<Musica> musicas;

    // =========================================================
    // Construtores
    // =========================================================

    public Playlist() {
        this("Nova Playlist", "Sem descricao");
    }

    public Playlist(String nome) {
        this(nome, "Sem descricao");
    }

    public Playlist(String nome, String descricao) {
        super(nome, descricao);
        this.musicas = new ArrayList<>();
    }

    // =========================================================
    // Implementacao da interface Reproduzivel (@Override)
    // =========================================================

    @Override
    public void reproduzir() {
        System.out.println("\nReproduzindo playlist: " + nome);
        if (musicas.isEmpty()) {
            System.out.println("  Nenhuma musica na playlist.");
            return;
        }
        for (int i = 0; i < musicas.size(); i++) {
            System.out.printf("  %d. %s - %s%n",
                i + 1, musicas.get(i).getTitulo(), musicas.get(i).getArtista());
        }
    }

    @Override
    public int getDuracaoTotal() {
        int total = 0;
        for (Musica m : musicas) {
            total += m.getDuracaoSegundos();
        }
        return total;
    }

    // =========================================================
    // Metodos de negocio
    // =========================================================

    public void adicionarMusica(Musica musica) {
        if (musica == null) {
            throw new IllegalArgumentException("Nao e possivel adicionar uma musica nula.");
        }
        musicas.add(musica);
        System.out.println("\"" + musica.getTitulo() + "\" adicionada a playlist \"" + nome + "\"!");
    }

    public void removerMusica(int indice) {
        if (indice < 1 || indice > musicas.size()) {
            System.out.println("Indice invalido! A playlist possui " + musicas.size() + " musica(s).");
            return;
        }
        Musica removida = musicas.remove(indice - 1);
        System.out.println("\"" + removida.getTitulo() + "\" removida da playlist!");
    }

    public void listarMusicas() {
        System.out.println("\nPlaylist: " + nome + " (" + musicas.size() + " musica(s))");
        if (!descricao.equals("Sem descricao")) {
            System.out.println("Descricao: " + descricao);
        }
        if (musicas.isEmpty()) {
            System.out.println("  Nenhuma musica adicionada ainda.");
            return;
        }
        for (int i = 0; i < musicas.size(); i++) {
            musicas.get(i).exibir(i + 1);
        }
        System.out.println("Duracao total: " + FormatadorTempo.formatarLongo(getDuracaoTotal()));
    }

    // =========================================================
    // Getters
    // =========================================================

    public int getTotalMusicas()          { return musicas.size(); }
    public ArrayList<Musica> getMusicas() { return new ArrayList<>(musicas); }

    @Override
    public String toString() {
        return String.format("Playlist{nome='%s', musicas=%d}", nome, musicas.size());
    }
}