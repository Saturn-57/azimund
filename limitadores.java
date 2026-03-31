import java.util.Scanner;

public class limitadores{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int dim = scanner.nextInt();
        int n[] = new int[dim];

        for (int i = 0; i < dim; i++) {
            System.out.println("digite o " + (i + 1) + "º numero inteiro: ");
            n[i] = scanner.nextInt();
        }

        int c;
        System.out.println("digite o numero limitador: ");
        c = scanner.nextInt();

        for (int i = 0; i < dim; i++) {
            if (n[i] > c) {
                System.out.println(n[i]);
            }
        }

        scanner.close();
    }
}