// Nome: Lucas Riazzi Silva Oliveira
// Matrícula: 1261944618

import java.util.Scanner;

public class App {

    public static void main(String[] args) throws Exception {

        Scanner input = new Scanner(System.in);

        System.out.println("\nPrograma para classificar o triângulo\n");

        int ladoA;
        int ladoB;
        int ladoC;

        System.out.print("Digite o lado A do triângulo: ");
        ladoA = input.nextInt();
        System.out.println();

        System.out.print("Digite o lado B do triângulo: ");
        ladoB = input.nextInt();
        System.out.println();

        System.out.print("Digite o lado C do triângulo: ");
        ladoC = input.nextInt();
        System.out.println();

        if (ladoA == ladoB && ladoA == ladoC) {
            System.out.println("Triângulo Equilátero");
        } else if (ladoA == ladoB || ladoA == ladoC || ladoB == ladoC) {
            System.out.println("Triângulo Isósceles");

        } else {
            System.out.println("Triângulo Escaleno");
        }

        input.close();
    }
}
