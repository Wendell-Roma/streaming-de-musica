package br.com.streaming.modelo;

// Entrega CP6

import br.com.streaming.util.FormatadorTempo;
import br.com.streaming.util.Validador;

public class Musica extends ItemReproducao {

    // =========================================================
    // Atributos privados
    // =========================================================
    private String artista;
    private int duracaoSegundos;
    private String genero;

    private static final String[] GENEROS_VALIDOS = {
        "Pop", "Rock", "Jazz", "Eletrônica", "Hip-Hop", "Clássica"
    };

    // =========================================================
    // Construtores
    // =========================================================

    public Musica() {
        this("Sem titulo", "Desconhecido", 1, "Pop");
    }

    public Musica(String titulo, String artista, int duracaoSegundos, String genero) {
        super(titulo, "Musica");
        setArtista(artista);
        setDuracaoSegundos(duracaoSegundos);
        setGenero(genero);
    }

    // =========================================================
    // Implementacao da interface Reproduzivel (@Override)
    // =========================================================

    @Override
    public void reproduzir() {
        System.out.println("Reproduzindo: " + nome + " - " + artista
            + " [" + FormatadorTempo.formatarSegundos(duracaoSegundos) + "]");
    }

    @Override
    public int getDuracaoTotal() {
        return duracaoSegundos;
    }

    // =========================================================
    // Getters
    // =========================================================

    public String getTitulo()         { return nome; }
    public String getArtista()        { return artista; }
    public int getDuracaoSegundos()   { return duracaoSegundos; }
    public int getDuracao()           { return duracaoSegundos; }
    public String getGenero()         { return genero; }

    public String getDuracaoFormatada() {
        return FormatadorTempo.formatarSegundos(duracaoSegundos);
    }

    // =========================================================
    // Setters com validacao
    // =========================================================

    public void setTitulo(String titulo) {
        Validador.exigirNaoVazio(titulo, "Titulo");
        this.nome = titulo.trim();
    }

    public void setArtista(String artista) {
        Validador.exigirNaoVazio(artista, "Artista");
        this.artista = artista.trim();
    }

    public void setDuracaoSegundos(int duracaoSegundos) {
        if (!Validador.isDuracaoValida(duracaoSegundos)) {
            throw new IllegalArgumentException(
                "Duracao deve ser maior que 0 e menor que 3600 segundos. Recebido: " + duracaoSegundos
            );
        }
        this.duracaoSegundos = duracaoSegundos;
    }

    public void setGenero(String genero) {
        if (genero == null) {
            throw new IllegalArgumentException("Genero nao pode ser nulo.");
        }
        for (String g : GENEROS_VALIDOS) {
            if (g.equalsIgnoreCase(genero.trim())) {
                this.genero = g;
                return;
            }
        }
        throw new IllegalArgumentException(
            "Genero invalido: \"" + genero + "\". Validos: Pop, Rock, Jazz, Eletrônica, Hip-Hop, Clássica."
        );
    }

    // =========================================================
    // Metodos utilitarios
    // =========================================================

    public boolean contemTitulo(String busca) {
        if (busca == null) return false;
        return nome.toLowerCase().contains(busca.toLowerCase());
    }

    public boolean contemArtista(String busca) {
        if (busca == null) return false;
        return artista.toLowerCase().contains(busca.toLowerCase());
    }

    public void exibir(int numero) {
        System.out.printf("%d. %s | %s | %s | %s%n",
            numero, nome, artista, getDuracaoFormatada(), genero);
    }

    @Override
    public String toString() {
        return String.format("Musica{titulo='%s', artista='%s', duracao=%s, genero='%s'}",
            nome, artista, getDuracaoFormatada(), genero);
    }
}