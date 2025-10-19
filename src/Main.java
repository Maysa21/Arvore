public class Main {
    public static void main(String[] args) {
        
        int[] elementos = {1, 2, 3, 10, 4, 5, 9, 7, 8, 6};

       
        ABB abb = new ABB();
        System.out.println("--- Árvore Binária de Busca (ABB) ---");
        System.out.print("Inserindo elementos na ordem: ");
        for (int e : elementos) {
            abb.inserir(e);
            System.out.print(e + " ");
        }

        System.out.print("Percurso em Pré-Ordem (estrutura da ABB): ");
        abb.preOrdem(abb.raiz);
        System.out.println();
        System.out.println("Altura da ABB: " + abb.getAltura());

        
        AVL avl = new AVL();
        System.out.println("--- Árvore AVL (Auto-Balanceada) ---");
        System.out.print("Inserindo elementos na ordem: ");
        for (int e : elementos) {
            avl.inserir(e);
            System.out.print(e + " ");
        }

        System.out.print("Percurso em Pré-Ordem (estrutura da AVL): ");
        avl.preOrdem(avl.raiz);
        System.out.println();
        System.out.println("Altura da AVL: " + avl.getAltura());
       
    }
}