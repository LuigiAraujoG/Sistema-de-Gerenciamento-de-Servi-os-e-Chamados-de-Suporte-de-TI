package model;

import estruturas.ListaDuplamenteEncadeada;
import estruturas.Pilha;
import model.enuns.Enums;

import java.time.Duration;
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
    private Enums.StatusChamado status;
    private Tecnicos tecnicoResponsavel;

    private String diagnostico; //RF14
    private String solucao; //TF14
    private boolean ativo = true; //remoção

    //Controle de SLA(RF15, 16, 17)

    private final long slaPrimeiraRespostaMin;
    private final long slaResolucaoMin;
    private LocalDateTime inicioPausaSla;
    private long minutosPausadosTotal;

    private final ListaDuplamenteEncadeada<Interacao> intaracoes = new ListaDuplamenteEncadeada<>();
    private final Pilha<AcaoHistorico> historico = new Pilha<>();

    public Chamado(String protocolo, Usuario solicitante, String setor, Categoria categoria,
                   String descricao, String patrimonio, LocalDateTime dataAbertura,
                   Enums.NivelImpacto impacto, Enums.NivelUrgencia urgencia,
                   long slaPrimeiraRespostaMin, long slaResolucaoMin) {
        this.protocolo = protocolo;
        this.solicitante = solicitante;
        this.setor = setor;
        this.categoria = categoria;
        this.descricao = descricao;
        this.patrimonio = patrimonio;
        this.dataAbertura = dataAbertura;
        this.impacto = impacto;
        this.urgencia = urgencia;
        this.prioridade = Enums.Prioridade.calcular(impacto, urgencia);
        this.status = Enums.StatusChamado.ABERTO;
        this.slaPrimeiraRespostaMin = slaPrimeiraRespostaMin;
        this.slaResolucaoMin = slaResolucaoMin;
    }

    //Calculo minutos decorridos descontando pausa em AGUARDANDO_USUARIO

    public long getMinutosDecorridosEfetivos(LocalDateTime agora) {
        LocalDateTime fim = (dataResolucao != null && status != Enums.StatusChamado.REABERTO)
                ? dataResolucao : agora;
        long total = Duration.between(dataAbertura, fim).toMinutes();
        long pausaAtual = (inicioPausaSla != null)
                ? Duration.between(inicioPausaSla, agora).toMinutes() : 0;
        return Math.max(0, total - minutosPausadosTotal - pausaAtual);
    }

    public boolean isSlaVencido(LocalDateTime agora) {
        return getMinutosDecorridosEfetivos(agora) > slaResolucaoMin;
    }

    //próximo dovencimento consimu >= 80% do SLA e ainda não venceu (RF16)
    public boolean isSlaProximoVencimento(LocalDateTime agora) {
        long decorrido = getMinutosDecorridosEfetivos(agora);
        return decorrido <= slaResolucaoMin && decorrido >= (slaResolucaoMin * 0.8);
    }

    public void pausarSla(LocalDateTime agora){
        if(inicioPausaSla == null) {
            inicioPausaSla = agora;}
    }

    public String getProtocolo() {
        return protocolo;
    }

    public Usuario getSolicitante() {
        return solicitante;
    }

    public String getSetor() {
        return setor;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getPatrimonio() {
        return patrimonio;
    }

    public void setPatrimonio(String patrimonio) {
        this.patrimonio = patrimonio;
    }

    public LocalDateTime getDataAbertura() {
        return dataAbertura;
    }

    public LocalDateTime getDataPrimeiraResposta() {
        return dataPrimeiraResposta;
    }

    public void setDataPrimeiraResposta(LocalDateTime dataPrimeiraResposta) {
        this.dataPrimeiraResposta = dataPrimeiraResposta;
    }

    public LocalDateTime getDataResolucao() {
        return dataResolucao;
    }

    public void setDataResolucao(LocalDateTime dataResolucao) {
        this.dataResolucao = dataResolucao;
    }

    public LocalDateTime getDataFechamamento() {
        return dataFechamamento;
    }

    public void setDataFechamamento(LocalDateTime dataFechamamento) {
        this.dataFechamamento = dataFechamamento;
    }

    public Enums.NivelImpacto getImpacto() {
        return impacto;
    }

    public Enums.NivelUrgencia getUrgencia() {
        return urgencia;
    }

    public Enums.Prioridade getPrioridade() {
        return prioridade;
    }

    public Enums.StatusChamado getStatus() {
        return status;
    }

    public void setStatus(Enums.StatusChamado status) {
        this.status = status;
    }

    public Tecnicos getTecnicoResponsavel() {
        return tecnicoResponsavel;
    }

    public void setTecnicoResponsavel(Tecnicos tecnicoResponsavel) {
        this.tecnicoResponsavel = tecnicoResponsavel;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getSolucao() {
        return solucao;
    }

    public void setSolucao(String solucao) {
        this.solucao = solucao;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public long getSlaPrimeiraRespostaMin() {
        return slaPrimeiraRespostaMin;
    }

    public long getSlaResolucaoMin() {
        return slaResolucaoMin;
    }

    public LocalDateTime getInicioPausaSla() {
        return inicioPausaSla;
    }

    public void setInicioPausaSla(LocalDateTime inicioPausaSla) {
        this.inicioPausaSla = inicioPausaSla;
    }

    public long getMinutosPausadosTotal() {
        return minutosPausadosTotal;
    }

    public void setMinutosPausadosTotal(long minutosPausadosTotal) {
        this.minutosPausadosTotal = minutosPausadosTotal;
    }

    public ListaDuplamenteEncadeada<Interacao> getIntaracoes() {
        return intaracoes;
    }

    public Pilha<AcaoHistorico> getHistorico() {
        return historico;
    }
}
