package estruturas;

    public class Pilha<T> {

        public static class NoPilha<T> {
            public T dado;
            public NoPilha<T> abaixo;

            public NoPilha(T dado) {
                this.dado = dado;
            }
        }

        private NoPilha<T> topo;
        private int tamanho;

        public void empilhar(T dado) {
            NoPilha<T> novo = new NoPilha<>(dado);
            novo.abaixo = topo;
            topo = novo;
            tamanho++;
        }

        public T desempilhar() {
            if (topo == null) return null;
            T dado = topo.dado;
            topo = topo.abaixo;
            tamanho--;
            return dado;
        }

        public T topo() {
            return topo != null ? topo.dado : null;
        }

        public NoPilha<T> getNoTopo() { return topo; }
        public boolean estaVazia() { return tamanho == 0; }
        public int getTamanho() { return tamanho; }
    }
