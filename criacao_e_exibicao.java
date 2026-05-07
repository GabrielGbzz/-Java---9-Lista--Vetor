
import java.util.Arrays;
import java.util.Scanner;

public class criacao_e_exibicao {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        System.out.println("escreva 5 numeros");
        int n = 5;
        int [] vet = new int[n];
        for (int i = 0; i < n; i++){
            vet[i] = sm.nextInt();
        }
        System.out.println("Os numeros são: " +  Arrays.toString(vet));

        sm.close();
    }
}
