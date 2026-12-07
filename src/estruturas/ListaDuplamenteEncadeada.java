package estruturas;

public class ListaDuplamenteEncadeada<T> {

    public static class No<T> {
        public T dado;
        public No<T> anterior;
        public No<T> proximo;

        public No(T dado) {
            this.dado = dado;
        }
    }

    private No<T> inicio;
    private No<T> fim;
    private int tamanho;

    public void inserirNoFim(T dado) {
        No<T> novo = new No<>(dado);
        if (inicio == null) {
            inicio = fim = novo;
        } else {
            fim.proximo = novo;
            novo.anterior = fim;
            fim = novo;
        }
        tamanho++;
    }

    public boolean remover(T dado) {
        No<T> atual = inicio;
        while (atual != null) {
            if (atual.dado.equals(dado)) {
                if (atual.anterior != null) atual.anterior.proximo = atual.proximo;
                else inicio = atual.proximo;

                if (atual.proximo != null) atual.proximo.anterior = atual.anterior;
                else fim = atual.anterior;

                tamanho--;
                return true;
            }
            atual = atual.proximo;
        }
        return false;
    }

    public No<T> getInicio() { return inicio; }
    public No<T> getFim() { return fim; }
    public int getTamanho() { return tamanho; }
    public boolean estaVazia() { return tamanho == 0; }
}
