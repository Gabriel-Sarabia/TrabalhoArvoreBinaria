public class ArvoreBinaria {
    No raiz;

    public ArvoreBinaria() {
        this.raiz = new No(null);
        System.out.println("Árvore Binária criada com sucesso!");
    }

    public void inserir(Integer conteudo) {
        No novoNo = new No(conteudo);
        if(estaVazia()) {
            this.raiz = novoNo;
        } else {
            inserirRecursivo(novoNo, this.raiz);
        }
    }

    public void inserirRecursivo(No novoNo, No atual) {
        if (atual.getConteudo() > novoNo.getConteudo()) {
            if (atual.getEsquerda() == null) {
                atual.setEsquerda(novoNo);
                return;
            } else {
                inserirRecursivo(novoNo, atual.getEsquerda());
            }
        } else if (atual.getConteudo() == novoNo.getConteudo()) {
            System.out.println("Não é possível informar nós repetidos.");
            return;
        } else {
            if (atual.getDireita() == null) {
                atual.setDireita(novoNo);
                return;
            } else {
                inserirRecursivo(novoNo, atual.getDireita());
            }
        }
    }

    public boolean estaVazia() {
        if(this.raiz.getConteudo() == null) {
            return true;
        } else {
            return false;
        }
    }

    private void preOrdem(No no) {
        if(no == null) return;
        System.out.println(no.getConteudo());
        preOrdem(no.getEsquerda());
        preOrdem(no.getDireita());
    }

    private void emOrdem(No no) {
        if(no == null) return;
        emOrdem(no.getEsquerda());
        System.out.println(no.getConteudo());
        emOrdem(no.getDireita());
    }

    private void posOrdem(No no) {
        if(no == null) return;
        posOrdem(no.getEsquerda());
        posOrdem(no.getDireita());
        System.out.println(no.getConteudo());
    }

    public void exibir(String percurso) {
        switch (percurso){
            case("Pre"): preOrdem(this.raiz); break;
            case("Em"): emOrdem(this.raiz); break;
            case("Pos"): posOrdem(this.raiz); break;
        }
    }

    public void remover(Integer conteudo) {
        if (!estaVazia()) {
            this.raiz = removerRecursivo(this.raiz, conteudo);
            if (this.raiz == null) {
                this.raiz = new No(null);
            }
        }
    }

    private No removerRecursivo(No atual, Integer conteudo) {
        if (atual == null) {
            return null;
        }

        if (conteudo < atual.getConteudo()) {
            atual.setEsquerda(removerRecursivo(atual.getEsquerda(), conteudo));
        } else if (conteudo > atual.getConteudo()) {
            atual.setDireita(removerRecursivo(atual.getDireita(), conteudo));
        } else {
            // Casos 1 e 2: Folha ou um filho à direita
            if (atual.getEsquerda() == null) return atual.getDireita();

            // Caso 3: Um filho à esquerda
            if (atual.getDireita() == null) return atual.getEsquerda();

            // Caso 4: Dois filhos (Sucessor - Menor dos maiores)
            atual.setConteudo(encontrarMinimo(atual.getDireita()));
            atual.setDireita(removerRecursivo(atual.getDireita(), atual.getConteudo()));
        }
        return atual;
    }

    private Integer encontrarMinimo(No atual) {
        Integer valorMinimo = atual.getConteudo();
        while (atual.getEsquerda() != null) {
            valorMinimo = atual.getEsquerda().getConteudo();
            atual = atual.getEsquerda();
        }
        return valorMinimo;
    }
}