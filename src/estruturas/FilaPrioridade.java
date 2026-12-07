package estruturas;

import model.Chamado;

import java.time.Duration;
import java.time.LocalDateTime;

public class FilaPrioridade {

    public static class NoFila {
        public Chamado chamado;
        public NoFila proximo;

        public NoFila(Chamado chamado) {
            this.chamado = chamado;
        }
    }

    private NoFila frente;
    private int tamanho;

    /**
     * Calcula prioridade efetiva considerando aging:
     * a cada 240 minutos (4h) de espera, o peso sobe +1 (teto 4 = CRITICA).
     */
    private int prioridadeEfetiva(Chamado c, LocalDateTime agora) {
        long minutosEspera = Duration.between(c.getDataAbertura(), agora).toMinutes();
        int bonusAging = (int) (minutosEspera / 240);
        return Math.min(4, c.getPrioridade().getPeso() + Math.max(0, bonusAging));
    }

    public void enfileirar(Chamado chamado, LocalDateTime agora) {
        NoFila novo = new NoFila(chamado);
        if (frente == null || temMaiorPrioridade(chamado, frente.chamado, agora)) {
            novo.proximo = frente;
            frente = novo;
        } else {
            NoFila atual = frente;
            while (atual.proximo != null && !temMaiorPrioridade(chamado, atual.proximo.chamado, agora)) {
                atual = atual.proximo;
            }
            novo.proximo = atual.proximo;
            atual.proximo = novo;
        }
        tamanho++;
    }

    private boolean temMaiorPrioridade(Chamado a, Chamado b, LocalDateTime agora) {
        int prioA = prioridadeEfetiva(a, agora);
        int prioB = prioridadeEfetiva(b, agora);
        if (prioA != prioB) return prioA > prioB;
        return a.getDataAbertura().isBefore(b.getDataAbertura());
    }

    public Chamado desenfileirar() {
        if (frente == null) return null;
        Chamado c = frente.chamado;
        frente = frente.proximo;
        tamanho--;
        return c;
    }

    public boolean removerEspecifico(String protocolo) {
        if (frente == null) return false;
        if (frente.chamado.getProtocolo().equals(protocolo)) {
            frente = frente.proximo;
            tamanho--;
            return true;
        }
        NoFila atual = frente;
        while (atual.proximo != null) {
            if (atual.proximo.chamado.getProtocolo().equals(protocolo)) {
                atual.proximo = atual.proximo.proximo;
                tamanho--;
                return true;
            }
            atual = atual.proximo;
        }
        return false;
    }

    public NoFila getFrente() { return frente; }
    public int getTamanho() { return tamanho; }
    public boolean estaVazia() { return tamanho == 0; }
}
