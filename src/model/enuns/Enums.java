package model.enuns;

public class Enums {

    public enum NivelImpacto {
        BAIXO(1), MEDIO(2), ALTO(3);
        private final int valor;
        NivelImpacto(int valor) { this.valor = valor; }
        public int getValor() { return valor; }
    }

    public enum NivelUrgencia {
        BAIXA(1), MEDIA(2), ALTA(3);
        private final int valor;
        NivelUrgencia(int valor) { this.valor = valor; }
        public int getValor() { return valor; }
    }

    public enum Prioridade {
        BAIXA(1), MEDIA(2), ALTA(3), CRITICA(4);
        private final int peso;
        Prioridade(int peso) { this.peso = peso; }
        public int getPeso() { return peso; }

        /** Matriz de Prioridade (RF06) */
        public static Prioridade calcular(NivelImpacto imp, NivelUrgencia urg) {
            int soma = imp.getValor() + urg.getValor();
            if (soma <= 2) return BAIXA;
            if (soma <= 4) return MEDIA;
            if (soma == 5) return ALTA;
            return CRITICA;
        }
    }

    /** Estados do ciclo de vida (RF12) */
    public enum StatusChamado {
        ABERTO, EM_TRIAGEM, EM_ATENDIMENTO, AGUARDANDO_USUARIO,
        AGUARDANDO_TERCEIRO, RESOLVIDO, FECHADO, REABERTO, CANCELADO
    }

    /** Ações registradas na Pilha (RF25 / RF26) */
    public enum TipoAcao {
        CRIACAO, EDICAO, ATRIBUICAO, MUDANCA_STATUS,
        COMENTARIO, TRANSFERENCIA, ENCERRAMENTO, CANCELAMENTO, ESTORNO_UNDO
    }
}
