package br.com.streaming.modelo;

// Entrega CP6

import br.com.streaming.util.Validador;
import java.util.ArrayList;

public class Usuario {

    protected String nome;
    protected String email;
    protected ArrayList<Playlist> playlists;
    protected ArrayList<Musica> historicoReproducao;

    // =========================================================
    // Construtor
    // =========================================================

    public Usuario(String nome, String email) {
        setNome(nome);
        setEmail(email);
        this.playlists = new ArrayList<>();
        this.historicoReproducao = new ArrayList<>();
    }

    // =========================================================
    // Metodos principais
    // =========================================================

    public void reproduzirMusica(Musica musica) {
        if (musica == null) {
            System.out.println("Musica invalida!");
            return;
        }
        System.out.println("Reproduzindo: " + musica.getTitulo() + " - " + musica.getArtista());
        historicoReproducao.add(musica);
    }

    public void exibirHistorico() {
        System.out.println("\n--- HISTORICO DE REPRODUCAO de " + nome + " ---");
        if (historicoReproducao.isEmpty()) {
            System.out.println("  Nenhuma musica reproduzida ainda.");
            return;
        }
        for (int i = 0; i < historicoReproducao.size(); i++) {
            historicoReproducao.get(i).exibir(i + 1);
        }
    }

    public void criarPlaylist(String nome) {
        Playlist nova = new Playlist(nome);
        playlists.add(nova);
        System.out.println("Playlist \"" + nome + "\" criada com sucesso!");
    }

    public void listarPlaylists() {
        System.out.println("\nPlaylists de " + nome + ":");
        if (playlists.isEmpty()) {
            System.out.println("  Nenhuma playlist criada ainda.");
            return;
        }
        for (int i = 0; i < playlists.size(); i++) {
            Playlist p = playlists.get(i);
            if (p instanceof PlaylistAutomatica) {
                PlaylistAutomatica pa = (PlaylistAutomatica) p;
                System.out.printf("  %d. [AUTO] %s (%d musica(s)) - criterio: %s%n",
                    i + 1, p.getNome(), p.getTotalMusicas(), pa.getCriterio());
            } else {
                System.out.printf("  %d. %s (%d musica(s))%n",
                    i + 1, p.getNome(), p.getTotalMusicas());
            }
        }
    }

    public Playlist getPlaylist(int indice) {
        if (indice < 1 || indice > playlists.size()) {
            System.out.println("Playlist invalida!");
            return null;
        }
        return playlists.get(indice - 1);
    }

    public void exibirDetalhes() {
        System.out.println("\n--- DETALHES DO USUARIO ---");
        System.out.println("Nome:         " + nome);
        System.out.println("Email:        " + email);
        System.out.println("Reproducoes:  " + historicoReproducao.size());
        System.out.println("Playlists:    " + playlists.size());
    }

    /** Metodo final — validacao critica que nao pode ser sobrescrita */
    public final boolean validarEmail(String email) {
        return Validador.isEmailValido(email);
    }

    // =========================================================
    // Getters e Setters
    // =========================================================

    public String getNome()  { return nome; }
    public String getEmail() { return email; }

    public int getTotalPlaylists()   { return playlists.size(); }
    public int getTotalReproducoes() { return historicoReproducao.size(); }

    public ArrayList<Playlist> getPlaylists() { return playlists; }

    public void setNome(String nome) {
        Validador.exigirNaoVazio(nome, "Nome");
        this.nome = nome.trim();
    }

    public void setEmail(String email) {
        Validador.exigirNaoVazio(email, "Email");
        this.email = email.trim();
    }

    @Override
    public String toString() {
        return String.format("Usuario{nome='%s', email='%s'}", nome, email);
    }
}