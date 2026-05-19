package org.example;
import java.util.Scanner;

public class Main {
    static void main() {

        int opcao = 0;
        int totalVagas, i = 0;
        String placa;
        String modelo;
        IO.print("Digite o numero de vagas: ");
        Scanner scanner = new Scanner(System.in);
        totalVagas = scanner.nextInt();
        scanner.nextLine();

        Estacionamento estacionamento = new Estacionamento(totalVagas);
        do{

            IO.println("Menu do Estacionamento");
            IO.println("1 - Registrar Estrada");
            IO.println("2 - Registrar Saida");
            IO.println("3 - Exibir Vagas Livres");
            IO.println("4 - Sair");
            IO.print("Opcao: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao){
                case 1:
                    if(i<=totalVagas) {
                        IO.println("######Registrando entrada######");
                        IO.print("Digite a placa do carro: ");
                        placa = scanner.nextLine();
                        IO.print("Digite a modelo do carro: ");
                        modelo = scanner.nextLine();
                        Veiculo veiculo = new Veiculo(placa, modelo);
                        estacionamento.registrarEntrada(veiculo);
                    }
                    break;

                case 2:
                    IO.println("######Registrando saida######");
                        placa = scanner.nextLine().trim();
                        estacionamento.registarSaida(placa);
                    break;

                case 3:
                    IO.println("######Consultando Vagas Livres######");
                    estacionamento.exibirVagas();
                    break;

                case 4:
                    IO.println("######Saindo######");
                    break;

                default:
                    IO.println("Digite novamente");
            }
        }while(opcao != 4);
    }
}
