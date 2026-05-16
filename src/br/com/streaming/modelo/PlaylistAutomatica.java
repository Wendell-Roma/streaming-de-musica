package br.com.streaming.modelo;

// Entrega CP6

import java.util.ArrayList;

public class PlaylistAutomatica extends Playlist {

    private String criterio;

    // =========================================================
    // Construtor
    // =========================================================

    public PlaylistAutomatica(String nome, String criterio) {
        super(nome, "Playlist gerada automaticamente pelo sistema");
        setCriterio(criterio);
    }

    // =========================================================
    // Sobrescrita (@Override)
    // =========================================================

    @Override
    public void reproduzir() {
        System.out.println("\n[Playlist Automatica]: " + nome);
        System.out.println("Criterio: " + criterio);
        System.out.println("Total de musicas: " + musicas.size());
        super.reproduzir();
    }

    // =========================================================
    // Metodos especificos
    // =========================================================

    public void atualizar(ArrayList<Musica> todasMusicas) {
        musicas.clear();

        if (todasMusicas == null || todasMusicas.isEmpty()) {
            System.out.println("Catalogo vazio, nao foi possivel gerar a playlist.");
            return;
        }

        if (criterio.equals("top")) {
            int limite = Math.min(10, todasMusicas.size());
            for (int i = 0; i < limite; i++) {
                musicas.add(todasMusicas.get(i));
            }
        } else if (criterio.equals("recomendadas")) {
            String[] generos = {"Pop", "Rock", "Jazz", "Eletrônica", "Hip-Hop", "Clássica"};
            for (String genero : generos) {
                for (Musica m : todasMusicas) {
                    if (m.getGenero().equalsIgnoreCase(genero)) {
                        musicas.add(m);
                        break;
                    }
                }
            }
        } else if (criterio.equals("recentes")) {
            int inicio = Math.max(0, todasMusicas.size() - 5);
            for (int i = inicio; i < todasMusicas.size(); i++) {
                musicas.add(todasMusicas.get(i));
            }
        }

        System.out.println("Playlist \"" + nome + "\" atualizada com " + musicas.size() + " musica(s).");
    }

    // =========================================================
    // Getters e Setters
    // =========================================================

    public String getCriterio() { return criterio; }

    public void setCriterio(String criterio) {
        if (criterio == null || criterio.trim().isEmpty()) {
            throw new IllegalArgumentException("Criterio nao pode ser vazio.");
        }
        String[] criteriosValidos = {"top", "recomendadas", "recentes"};
        for (String c : criteriosValidos) {
            if (c.equalsIgnoreCase(criterio.trim())) {
                this.criterio = c.toLowerCase();
                return;
            }
        }
        throw new IllegalArgumentException(
            "Criterio invalido: \"" + criterio + "\". Use: top, recomendadas ou recentes."
        );
    }

    @Override
    public String toString() {
        return String.format("PlaylistAutomatica{nome='%s', criterio='%s', musicas=%d}",
            nome, criterio, musicas.size());
    }
}