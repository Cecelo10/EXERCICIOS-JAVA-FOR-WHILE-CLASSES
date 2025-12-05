package ROBOS;

import java.util.Scanner;

public class MHSF01 {
    static void main() {
        System.out.println("*************************************************");
        System.out.println("* Aluno: Marcelo Henrique Seridó Filho - RA:0023671 *");
        System.out.println("* Classe: MHSF01 -  A Corrida dos Robôs          *");
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome do robo: ");
        String nome = sc.nextLine();

        System.out.print("Digite o numero de voltas: ");
        int voltas = sc.nextInt();

        for (int i = 1; i <= voltas; i++) {
            System.out.println(nome + " completou a volta " + i + "!");
        }

        System.out.println("Corrida finalizada! " + nome + " completou todas as voltas!");

        sc.close();
    }
}

