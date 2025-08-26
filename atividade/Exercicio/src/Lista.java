public class Lista {

    private Celula cabeca;
    private Celula cauda;
    private int totalElementos = 0;

    public void adicionarNoComeco(Object elemento) {
        Celula celula = new Celula(this.cabeca, elemento);
        this.cabeca = celula;
        if (this.totalElementos == 0) {
            this.cauda = celula;
        }
        this.totalElementos++;
    }

    public void adicionarNoFinal(Object elemento) {
        if (this.totalElementos == 0) {
            adicionarNoComeco(elemento);
        } else {
            Celula celula = new Celula(elemento);
            this.cauda.setProximo(celula);
            this.cauda = celula;
            this.totalElementos++;
        }
    }

    public void adicionarNaPosicao(int posicao, Object elemento) {
        if (posicao < 0 || posicao > this.totalElementos) {
            throw new IllegalArgumentException("Posição inválida");
        }

        if (posicao == 0) {
            adicionarNoComeco(elemento);
        } else if (posicao == this.totalElementos) {
            adicionarNoFinal(elemento);
        } else {
            Celula anterior = this.cabeca;
            for (int i = 0; i < posicao - 1; i++) {
                anterior = anterior.getProximo();
            }

            Celula nova = new Celula(anterior.getProximo(), elemento);
            anterior.setProximo(nova);
            this.totalElementos++;
        }
    }

    public void removerDaPosicao(int posicao) {
        if (posicao < 0 || posicao >= this.totalElementos) {
            throw new IllegalArgumentException("Posição inválida");
        }

        if (posicao == 0) {
            this.cabeca = this.cabeca.getProximo();
            if (this.totalElementos == 1) {
                this.cauda = null;
            }
        } else {
            Celula anterior = this.cabeca;
            for (int i = 0; i < posicao - 1; i++) {
                anterior = anterior.getProximo();
            }

            Celula removida = anterior.getProximo();
            anterior.setProximo(removida.getProximo());

            if (removida == this.cauda) {
                this.cauda = anterior;
            }
        }

        this.totalElementos--;
    }

    public void listarElementos() {
        Celula atual = this.cabeca;

        while (atual != null) {
            System.out.print(atual.getElemento());
            atual = atual.getProximo();
            if (atual != null) {
                System.out.print(" -> ");
            }
        }

        System.out.println();
    }
}
