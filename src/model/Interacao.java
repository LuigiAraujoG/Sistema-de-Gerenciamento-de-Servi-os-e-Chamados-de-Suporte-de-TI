package model;

import java.time.LocalDateTime;

public class Interacao {
    private final LocalDateTime dataHora;
    private final String autor;
    private final String mensagem;

    public Interacao(LocalDateTime dataHora, String autor, String mensagem) {
        this.dataHora = dataHora;
        this.autor = autor;
        this.mensagem = mensagem;
    }

    @Override
    public String toString() {
        return "[" + dataHora + "] " + autor + ": " + mensagem;
    }
}
