import java.util.Arrays;
import java.util.Scanner;

public class soma_de_elementos {
    public static void main(String[] args) {
        int soma = 0;
        Scanner sm = new Scanner(System.in);
        int n = 2;
        int[] vet = new int[n];
        System.out.println("Digite 2 numeros para uma soma");
        for (int i = 0; i < n; i++){
            vet[i]  = sm.nextInt();
            soma +=vet[i];
        }
        System.out.println("Sua soma é: " + soma);


    }
}

