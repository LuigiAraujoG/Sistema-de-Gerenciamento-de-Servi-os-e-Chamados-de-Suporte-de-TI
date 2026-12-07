package model;

import model.enuns.Enums;

import java.time.LocalDateTime;

public class AcaoHistorico {
    private final String protocoloChamado;
    private final Enums.TipoAcao tipo;
    private final LocalDateTime dataHora;
    private final String descricao;
    private final boolean reversivel;
    private final Object estadoAnterior; //historico

    public AcaoHistorico(String protocoloChamado, Enums.TipoAcao tipo, LocalDateTime dataHora, String descricao, boolean reversivel, Object estadoAnterior) {
        this.protocoloChamado = protocoloChamado;
        this.tipo = tipo;
        this.dataHora = dataHora;
        this.descricao = descricao;
        this.reversivel = reversivel;
        this.estadoAnterior = estadoAnterior;
    }

    public String getProtocoloChamado() {
        return protocoloChamado;
    }

    public Enums.TipoAcao getTipo() {
        return tipo;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean isReversivel() {
        return reversivel;
    }

    public Object getEstadoAnterior() {
        return estadoAnterior;
    }

    @Override
    public String toString() {
        return "[" + dataHora + "] (" + tipo + ") Chamado " + protocoloChamado + ": " + descricao;
    }
}
