package br.com.streaming.util;

// Entrega CP6

public class FormatadorTempo {

    /**
     * Converte segundos para o formato MM:SS.
     * Ex.: 214 -> "3:34"
     */
    public static String formatarSegundos(int segundos) {
        return String.format("%d:%02d", segundos / 60, segundos % 60);
    }

    /**
     * Converte segundos para formato hh:mm:ss (para duracoes longas).
     * Ex.: 3725 -> "1:02:05"
     */
    public static String formatarLongo(int segundos) {
        int horas   = segundos / 3600;
        int minutos = (segundos % 3600) / 60;
        int segs    = segundos % 60;
        if (horas > 0) {
            return String.format("%d:%02d:%02d", horas, minutos, segs);
        }
        return String.format("%d:%02d", minutos, segs);
    }
}