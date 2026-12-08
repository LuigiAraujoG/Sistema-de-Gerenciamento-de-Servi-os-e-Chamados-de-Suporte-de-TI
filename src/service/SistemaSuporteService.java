package service;

import estruturas.FilaPrioridade;
import estruturas.ListaDuplamenteEncadeada;
import estruturas.Pilha;
import model.*;
import model.enuns.Enums;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

public class SistemaSuporteService {
    private final ListaDuplamenteEncadeada<Usuario> usuarios = new ListaDuplamenteEncadeada<>();
    private final ListaDuplamenteEncadeada<Tecnico> tecnicos = new ListaDuplamenteEncadeada<>();
    private final ListaDuplamenteEncadeada<Categoria> categorias  = new ListaDuplamenteEncadeada<>();
    private final ListaDuplamenteEncadeada<Chamado> chamados  = new ListaDuplamenteEncadeada<>();
    private final FilaPrioridade filaAtendimento = new FilaPrioridade();
    private final Pilha<AcaoHistorico> pilhaGlobalDesfazer = new Pilha<>();

    private LocalDateTime relogioTeste = LocalDateTime.of(2026, 5, 10, 8, 0);
    private int protocoloSequencial = 1;
    private final int limiteChamadosPorTecnico = 3; // RF11

    // configurações de SLA em minutos RF15 [crítica, alta, media, baixa]
    private final long[] slaRespMin = {15, 30, 60, 120};
    private final long[] slaResolMin = {120, 240, 480, 1440};

    public LocalDateTime getRelogioTeste() {return  relogioTeste;}

    public void avançarTempoRelogioTeste(long minutos) { //verificação para impedir adicionar tempo negativo
        if (minutos <= 0) throw new IllegalArgumentException("Minutos deve ser maior que zero");
        relogioTeste = relogioTeste.plusMinutes(minutos);
    }

    // RF01, 02. 03
    public void cadastrarUsuario(String id, String nome, String setor, String contato) {
        if (buscarUsuario(id) != null){
            throw new IllegalArgumentException("ID de usuario duplicado");
            usuarios.inserirNoFim(new Usuario(id, nome, setor, contato));
        }
    }

    //RF04, 05, 06, 08, 15

    public void cadastrarUsuario(String id, String nome, String setor, String contato) {
        if (buscarUsuario(id) != null) throw new IllegalArgumentException("ID de usuario duplicado.");
        usuarios.inserirNoFim(new Usuario(id, nome, setor, contato));
    }

    public void cadastrarTecnico(String id, String nome, String especialidade, boolean disponivel) {
        if (buscarTecnico(id) != null) throw new IllegalArgumentException("ID de tecnico duplicado.");
        tecnicos.inserirNoFim(new Tecnico(id, nome, especialidade, disponivel));
    }

    public void cadastrarCategoria(String id, String nome) {
        if (buscarCategoria(id) != null) throw new IllegalArgumentException("ID de categoria duplicado.");
        categorias.inserirNoFim(new Categoria(id, nome));
    }


    public Usuario buscarUsuario(String id) {
        var no = usuarios.getInicio();
        while (no != null) {
            if (no.dado.getID().equalsIgnoreCase(id)) return  no.dado;
            no = no.proximo;
        }
    }

    public Tecnico buscarTecnico(String id) {
        var no = tecnicos.getInicio();
        while (no != null) {
            if (no.dado.getId().equalsIgnoreCase(id)) return no.dado;
            no = no.proximo;
        }
        return null;
    }

    public Categoria buscarCategoria(String id) {
        var no = categorias.getInicio();
        while (no != null) {
            if (no.dado.getId().equalsIgnoreCase(id)) return no.dado;
            no = no.proximo;
        }
        return null;
    }

    public Chamado buscarChamado(String protocolo) {
        var no = chamados.getInicio();
        while (no != null) {
            if (no.dado.getProtocolo().equalsIgnoreCase(protocolo)) return no.dado;
            no = no.proximo;
        }
        return null;
    }
    public Chamado abrirChamado(String idSolicitante, String idCategoria, String descricao, String patrimonio, Enums.NivelImpacto impacto,
                                Enums.NivelUrgencia urgencia){
        Usuario u = buscarUsuario(idSolicitante);
        if (u == null) throw new IllegalArgumentException("Solicitante não encontrado");
        Categoria cat = buscarUsuario(idCategoria);
        if (cat == null) throw new IllegalArgumentException("Categoria não encontrada");

        String protocolo = String.format("CH-%04d", protocoloSequencial++);
        Enums.Prioridade prio = Enums.Prioridade.calcular(impacto, urgencia);
        int idxSla = 4 - prio.getPeso(); //CRITICA(4)->0, ALTA(3)->1, MEDIA(2)->2, BAIXA(1)->3

        Chamado c = new Chamado(protocolo, u, u.getSetor(), cat, descricao, patrimonio,
                relogioTeste, impacto, urgencia, slaRespMin[idxSla], slaResolMin[idxSla]);

        chamados.inserirNoFim(c);
        filaAtendimento.enfileirar(c, relogioTeste);
        registrarAcao(c, Enums.TipoAcao.CRIACAO, "Chamado aberto com prioridade " + prio, false, null);
        return c;
    }
    //RF 07 ação reversível 1
    public void editarChamadoAberto(String protocolo, String novaDescricao, String idNovaCategoria) {
        Chamado c = validarChamadoExistente(protocolo);
        if (c.getStatus() != Enums.StatusChamado.ABERTO){
            throw new IllegalStateException("Edição permitida apenas para chamados ABERTOS.");
        }
        Categoria novaCat = buscarCategoria(idNovaCategoria);
        if (novaCat == null) throw new IllegalArgumentException("Categoria inválida");

        Object[] snapshot = new Object[]{c.getDescricao(), c.getCategoria()};
        c.setDescricao(novaDescricao);
        c.setCategoria(novaCat);
        registrarAcao(c, Enums.TipoAcao.EDICAO, "Desscrição/Cateogria editadas.", true, snapshot);
    }

    //RF09
    public void exibirFila() {
        if (filaAtendimento.estaVazia()){
            System.out.println("Fila de atendimento vazia.");
            return;
        }
        var no = filaAtendimento.getFrente();
        int pos = 1;
        while (no != null) {
            Chamado c = no.chamado;
            long min = Duration.between(c.getDataAbertura(), relogioTeste).toMinutes();
            System.out.printf("%dª | %s | Cat: %s | Prio: %s | Setor: %s | Espera: %d min%n");
            System.out.printf("%dº | %s | Cat: %s | Prio: %s | Setor: %s | Espera: %d min%n",
                    pos++, c.getProtocolo(), c.getCategoria().getNome(), c.getPrioridade(), c.getSetor(), min);
            no = no.proximo;
        }
    }

    //RF10, 11
    public Chamado atenderProximoDaFila(String idTecnico){
        Tecnico t = validarTecnicoParaAtribuicao(idTecnico);
        Chamado c = filaAtendimento.desenfileirar();
        if (c == null) throw new IllegalArgumentException("Não há chamados na fila");

        c.setTecnicoResponsavel(t);
        t.incrementarCarga();
        c.setStatus(Enums.StatusChamado.EM_ATENDIMENTO);
        if (c.getDataPrimeiraResposta() == null) c.setDataPrimeiraResposta(relogioTeste);

        registrarAcao(c, Enums.TipoAcao.ATRIBUICAO, "Atribuido ao tecnico " + t.getNome(), false, null);
        return c;
    }

    private Tecnico validarTecnicoParaAtribuicao(String idTecnico) {
        Tecnico t = buscarTecnico(idTecnico);
        if (t == null) throw new IllegalArgumentException("Tecnico não encontrado.");
        if (!t.isDisponivel()) throw new IllegalStateException("Tecnico indisponivel (RF11).");
        if (t.getChamadosAtivos() >= limiteChamadosPorTecnico) {
            throw new IllegalStateException("Tecnico atingiu limite de " + limiteChamadosPorTecnico + " chamados (RF11).");
        }
        return t;
    }

    //rf 12, 17 ação reversivel 2
    public void alterarStatus(String protocolo, Enums.StatusChamado novoStatus) {
        Chamado c = validarChamadoExistente(protocolo);
        Enums.StatusChamado anterior = c.getStatus();
        if (anterior == Enums.StatusChamado.FECHADO || anterior == Enums.StatusChamado.CANCELADO){
            throw new IllegalStateException("Chamado fechado/cancelado não pode mudar de status diretamente.");
        }

        //controle pausa do SLA RF17
        if (novoStatus == Enums.StatusChamado.AGUARDANDO_USUARIO) c.pausarSla(relogioSimulado);
        else if (anterior == Enums.StatusChamado.AGUARDANDO_USUARIO) c.retomarSla(relogioSimulado);

        if (novoStatus == Enums.StatusChamado.RESOLVIDO) {
            c.setDataResolucao(relogioSimulado);
            if (c.getTecnicoResponsavel() != null) c.getTecnicoResponsavel().decrementarCarga();
        }

        c.setStatus(novoStatus);
        registrarAcao(c, Enums.TipoAcao.MUDANCA_STATUS,
                "Status alterado de " + anterior + " para " + novoStatus, true, anterior);
    }


}
