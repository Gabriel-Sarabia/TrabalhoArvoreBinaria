public class Main {
    public static void main(String[] args) {
        ArvoreBinaria arvore = new ArvoreBinaria();

        arvore.inserir(0); arvore.inserir(-3); arvore.inserir(-5);
        arvore.inserir(-4); arvore.inserir(5); arvore.inserir(3);
        arvore.inserir(4); arvore.inserir(10); arvore.inserir(7); arvore.inserir(9);

        System.out.println("\n--- ÁRVORE ORIGINAL (EM ORDEM) ---");
        arvore.exibir("Em");

        System.out.println("\n[Teste] Removendo nó com dois filhos (5):");
        arvore.remover(5);

        System.out.println("\n--- ÁRVORE APÓS REMOÇÃO (EM ORDEM) ---");
        arvore.exibir("Em");
    }
}