package model;

import model.enuns.Enums;

import java.time.LocalDateTime;

public class Chamado {
    private final String protocolo;
    private final Usuario solicitante;
    private final String setor;
    private Categoria categoria;
    private String descricao;
    private String patrimonio; //RF05
    private final LocalDateTime dataAbertura;
    private LocalDateTime dataPrimeiraResposta;
    private LocalDateTime dataResolucao;
    private LocalDateTime dataFechamamento;

    private final Enums.NivelImpacto impacto;
    private  final Enums.NivelUrgencia urgencia;
    private final Enums.Prioridade prioridade;

}
