import java.util.Scanner;

public class busca_no_vetor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] num = {10, 30, 11, 20, 25};
        boolean enco = false;
        System.out.println("Digite um numero");
        int n = sc.nextInt();
        for (int i = 0; i != num.length; i++) {
            if (n == num.length) {

                enco = true;
                break;
            }
        }
        System.out.println("O numero digitado é igual dos presentes no vetor:" );





    }
}