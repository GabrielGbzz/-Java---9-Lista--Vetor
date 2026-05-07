public class inversao_do_vetor {
    public static void main(String[] args) {
        // 1. Criar e inicializar o vetor com 5 números
        int[] numeros = {10, 20, 30, 40, 50};

        System.out.println("Vetor original:");
        for (int num : numeros) {
            System.out.print(num + " ");
        }

        // 2. Exibir na ordem inversa
        System.out.println("\n\nVetor na ordem inversa:");
        // Começa do último índice (tamanho - 1) até o índice 0
        for (int i = numeros.length - 1; i >= 0; i--) {
            System.out.print(numeros[i] + " ");
        }
    }
}

