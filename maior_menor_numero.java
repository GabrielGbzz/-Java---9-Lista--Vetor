import java.util.Scanner;

public class maior_menor_numero {
    public static void main(String[] args) {

        Scanner sm = new Scanner(System.in);
        System.out.println("Deseja executar o programa? ;)");
        String l = sm.nextLine();
        if (l.equalsIgnoreCase("Sim")) {
            do {


                int maior;
                int menor;
                menor = Integer.MAX_VALUE;
                maior = Integer.MIN_VALUE;
                int n = 5;
                int[] vet = new int[n];
                System.out.println("Digite 5 números");

                for (int i = 0; i < n; i++) {
                    vet[i] = sm.nextInt();

                    if (vet[i] > maior) {
                        maior = vet[i];
                    }
                    if (vet[i] < menor) {
                        menor = vet[i];
                    }


                }
                System.out.println("Maior: " + maior);
                System.out.println("Menor: " + menor);
                System.out.println("Deseja sair do programa?");
                l = sm.next();
                if (l.equals("Sim")) break;


            }while (!l.equalsIgnoreCase("Sim"));

        }
        else{
            System.out.println("Programa não iniciado ;(");}

    }
}
