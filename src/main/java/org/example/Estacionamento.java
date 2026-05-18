package org.example;
import java.util.ArrayList;

public class Estacionamento {
    private ArrayList<Vaga> vagas;
    private ArrayList<Ticket> ticketsAbertos;

    public Estacionamento(int totalVagas) {
        this.vagas = new ArrayList<>();

        for(int i = 1; i <= totalVagas; i++){
            Vaga novaVaga = new Vaga(i);
            this.vagas.add(novaVaga);
        }
    }
    public void exibirVagas(){
        int contador = 0;
        System.out.println("Vagas:");

        for(Vaga vaga : this.vagas){
            if(!vaga.isOcupada()){
                System.out.print("[ Vaga " + vaga.getNumero() + " ] ");
                contador++;
            }
        }
        System.out.println("Total Vagas: " + contador);
    }

    public void registrarEntrada(Veiculo veiculo){
        for(Vaga vaga : this.vagas){
            if(!vaga.isOcupada()){
                vaga.estacionar(veiculo);
            }

        }
    }


}
