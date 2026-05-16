package br.com.streaming.modelo;

// Entrega CP6

import br.com.streaming.servico.Baixavel;
import java.util.ArrayList;

public class UsuarioPremium extends Usuario implements Baixavel {

    private String plano;
    private ArrayList<Musica> musicasBaixadas;

    // =========================================================
    // Construtores — sobrecarga
    // =========================================================

    public UsuarioPremium(String nome, String email) {
        this(nome, email, "Mensal");
    }

    public UsuarioPremium(String nome, String email, String plano) {
        super(nome, email);
        setPlano(plano);
        this.musicasBaixadas = new ArrayList<>();
    }

    // =========================================================
    // Sobrescrita (@Override)
    // =========================================================

    @Override
    public void reproduzirMusica(Musica musica) {
        if (musica == null) {
            System.out.println("Musica invalida!");
            return;
        }
        System.out.println("Reproduzindo em ALTA QUALIDADE: "
            + musica.getTitulo() + " - " + musica.getArtista());
        historicoReproducao.add(musica);
    }

    @Override
    public void criarPlaylist(String nome) {
        super.criarPlaylist(nome);
    }

    @Override
    public void exibirDetalhes() {
        super.exibirDetalhes();
        System.out.println("Tipo:         Premium");
        System.out.println("Plano:        " + plano);
        System.out.println("Baixadas:     " + musicasBaixadas.size() + " musica(s)");
    }

    // =========================================================
    // Implementacao da interface Baixavel (@Override)
    // =========================================================

    @Override
    public void baixar(Musica musica) {
        if (musica == null) {
            System.out.println("Musica invalida!");
            return;
        }
        if (estaBaixada(musica)) {
            System.out.println("\"" + musica.getTitulo() + "\" ja esta baixada!");
            return;
        }
        musicasBaixadas.add(musica);
        System.out.println("Musica baixada: " + musica.getTitulo() + " - " + musica.getArtista());
    }

    @Override
    public void removerDownload(Musica musica) {
        if (musica == null) return;
        for (int i = 0; i < musicasBaixadas.size(); i++) {
            Musica m = musicasBaixadas.get(i);
            if (m.getTitulo().equals(musica.getTitulo())
                    && m.getArtista().equals(musica.getArtista())) {
                musicasBaixadas.remove(i);
                System.out.println("Download removido: " + musica.getTitulo());
                return;
            }
        }
        System.out.println("Musica nao encontrada nos downloads.");
    }

    @Override
    public boolean estaBaixada(Musica musica) {
        if (musica == null) return false;
        for (Musica m : musicasBaixadas) {
            if (m.getTitulo().equals(musica.getTitulo())
                    && m.getArtista().equals(musica.getArtista())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int getTamanhoBaixados() {
        return musicasBaixadas.size();
    }

    // =========================================================
    // Metodos especificos
    // =========================================================

    /** Mantido para compatibilidade com chamadas do StreamingMusica */
    public void baixarMusica(Musica musica) {
        baixar(musica);
    }

    public void listarMusicasBaixadas() {
        System.out.println("\n--- MUSICAS BAIXADAS por " + nome + " ---");
        if (musicasBaixadas.isEmpty()) {
            System.out.println("  Nenhuma musica baixada ainda.");
            return;
        }
        for (int i = 0; i < musicasBaixadas.size(); i++) {
            musicasBaixadas.get(i).exibir(i + 1);
        }
    }

    public ArrayList<Musica> getMusicasBaixadas() {
        return new ArrayList<>(musicasBaixadas);
    }

    // =========================================================
    // Getters e Setters
    // =========================================================

    public String getPlano() { return plano; }

    public void setPlano(String plano) {
        if (plano == null || plano.trim().isEmpty()) {
            throw new IllegalArgumentException("Plano nao pode ser vazio.");
        }
        String[] planosValidos = {"Mensal", "Anual", "Familiar"};
        for (String p : planosValidos) {
            if (p.equalsIgnoreCase(plano.trim())) {
                this.plano = p;
                return;
            }
        }
        throw new IllegalArgumentException("Plano invalido. Use: Mensal, Anual ou Familiar.");
    }

    public int getTotalBaixadas() { return musicasBaixadas.size(); }

    @Override
    public String toString() {
        return String.format("UsuarioPremium{nome='%s', email='%s', plano='%s', baixadas=%d}",
            nome, email, plano, musicasBaixadas.size());
    }
}