package br.com.streaming.util;

// Entrega CP6

public class Validador {

    private static final String[] GENEROS_VALIDOS = {
        "Pop", "Rock", "Jazz", "Eletronica", "Hip-Hop", "Classica"
    };

    /** Verifica se uma String e nula ou vazia */
    public static boolean isVazio(String valor) {
        return valor == null || valor.trim().isEmpty();
    }

    /** Lanca excecao se a String for nula ou vazia */
    public static void exigirNaoVazio(String valor, String nomeCampo) {
        if (isVazio(valor)) {
            throw new IllegalArgumentException(nomeCampo + " nao pode ser nulo ou vazio.");
        }
    }

    /** Valida email: deve conter '@' e '.' */
    public static boolean isEmailValido(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }

    /** Valida duracao: deve ser entre 1 e 3599 segundos */
    public static boolean isDuracaoValida(int segundos) {
        return segundos > 0 && segundos < 3600;
    }

    /**
     * Verifica se o genero esta na lista valida (case-insensitive).
     * Retorna a forma canonica se valido, ou null se invalido.
     */
    public static String normalizarGenero(String genero) {
        if (genero == null) return null;
        for (String g : GENEROS_VALIDOS) {
            if (g.equalsIgnoreCase(genero.trim())) return g;
        }
        return null;
    }
}