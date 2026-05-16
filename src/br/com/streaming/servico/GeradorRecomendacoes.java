package br.com.streaming.servico;

// Entrega CP6

import br.com.streaming.modelo.Musica;
import br.com.streaming.modelo.PlaylistAutomatica;
import java.util.ArrayList;

public class GeradorRecomendacoes {

    public static PlaylistAutomatica gerar(String criterio, ArrayList<Musica> catalogo) {
        String nome;
        switch (criterio.toLowerCase()) {
            case "recomendadas": nome = "Recomendadas para Voce"; break;
            case "recentes":     nome = "Adicionadas Recentemente"; break;
            default:             nome = "Top 10 Mais Tocadas"; criterio = "top"; break;
        }

        PlaylistAutomatica playlist = new PlaylistAutomatica(nome, criterio);
        playlist.atualizar(catalogo);
        return playlist;
    }

    public static void exibirDistribuicaoGeneros(ArrayList<Musica> catalogo) {
        String[] generos = {"Pop", "Rock", "Jazz", "Eletronica", "Hip-Hop", "Classica"};
        System.out.println("\n--- DISTRIBUICAO POR GENERO ---");
        for (String g : generos) {
            int count = 0;
            for (Musica m : catalogo) {
                if (m.getGenero().equalsIgnoreCase(g)) count++;
            }
            if (count > 0) {
                System.out.printf("  %-12s : %d musica(s)%n", g, count);
            }
        }
    }
}