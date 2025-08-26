public class Principal {
    public static void main(String[] args) {

        Lista lista = new Lista();

        lista.adicionarNoFinal("A");
        lista.adicionarNoFinal("B");
        lista.adicionarNoFinal("C");

        System.out.println("Lista inicial:");
        lista.listarElementos(); 

        lista.adicionarNaPosicao(1, "X");
        System.out.println("\nDepois de adicionar 'X' na posição 1:");
        lista.listarElementos();  

        lista.removerDaPosicao(2);
        System.out.println("\nDepois de remover o elemento na posição 2:");
        lista.listarElementos(); 

        lista.adicionarNoComeco("Z");
        System.out.println("\nDepois de adicionar 'Z' no começo:");
        lista.listarElementos();  

        lista.removerDaPosicao(0);
        System.out.println("\nDepois de remover da posição 0:");
        lista.listarElementos(); 
    }
}
