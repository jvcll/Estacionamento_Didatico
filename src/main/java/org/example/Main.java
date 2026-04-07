package org.example;
import java.util.Scanner;

public class Main {
    static void main() {

        int opcao;
        int totalVagas;
        IO.println("Digite o numero de vagas: ");
        Scanner totalVagasS = new Scanner(System.in);
        totalVagas = totalVagasS.nextInt();
        totalVagasS.nextLine();

        Estacionamento estacionamento = new Estacionamento(totalVagas);
        do{
            IO.println("Menu do Estacionamento");
            IO.println("1 - Registrar Estrada");
            IO.println("2 - Registrar Saida");
            IO.println("3 - Exibir Vagas Livres");
            IO.println("4 - Exibir Veiculos Registrados");
            IO.println("5 - Sair");
            IO.print("opcao: ");
            Scanner opcaoS = new Scanner(System.in);
            opcao = opcaoS.nextInt();
            opcaoS.nextLine();
            switch (opcao){
                case 1:
                    IO.println("Case 1");
                    break;

                case 2:

                    break;

                case 3:

                    break;

                case 4:

                    break;
                case 5:
                    IO.println("Saindo");
                    break;

                default:
                    IO.println("Digite novamente");
            }
        }while(opcao != 5);
    }
}
