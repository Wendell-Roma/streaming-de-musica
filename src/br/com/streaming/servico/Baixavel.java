package br.com.streaming.servico;

// Entrega CP6

import br.com.streaming.modelo.Musica;

public interface Baixavel {

    /** Baixa uma musica para uso offline */
    void baixar(Musica musica);

    /** Remove o download de uma musica */
    void removerDownload(Musica musica);

    /** Verifica se uma musica ja foi baixada */
    boolean estaBaixada(Musica musica);

    /** Retorna a quantidade de musicas baixadas */
    int getTamanhoBaixados();
}