package br.com.streaming.servico;

// Entrega CP6

public interface Reproduzivel {

    /** Inicia a reproducao */
    void reproduzir();

    /** Pausa a reproducao */
    void pausar();

    /** Para completamente a reproducao */
    void parar();

    /** Retorna a duracao total em segundos */
    int getDuracaoTotal();
}