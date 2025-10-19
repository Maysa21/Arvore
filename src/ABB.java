public class ABB {
    No raiz;

    public ABB() {
        raiz = null;
    }

    public void inserir(int valor) {
        raiz = inserirRecursivo(raiz, valor);
    }

    private No inserirRecursivo(No atual, int valor) {
        if (atual == null) {
            return new No(valor);
        }

        if (valor < atual.valor) {
            atual.esquerda = inserirRecursivo(atual.esquerda, valor);
        } else if (valor > atual.valor) {
            atual.direita = inserirRecursivo(atual.direita, valor);
        }

        return atual;
    }

    public void preOrdem(No no) {
        if (no != null) {
            System.out.print(no.valor + " ");
            preOrdem(no.esquerda);
            preOrdem(no.direita);
        }
    }
    
    private int getAltura(No no) {
        if (no == null) {
            return 0;
        }
        return 1 + Math.max(getAltura(no.esquerda), getAltura(no.direita));
    }

    public int getAltura() {
        return getAltura(raiz);
    }
}