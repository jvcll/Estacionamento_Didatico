package org.example;
import java.util.ArrayList;

public class Estacionamento {
    private final ArrayList<Vaga> vagas;
    private ArrayList<Ticket> ticketsAbertos;

    public Estacionamento(int totalVagas) {
        this.vagas = new ArrayList<Vaga>();

        for(int i = 1; i <= totalVagas; i++){
            Vaga novaVaga = new Vaga();
            vagas.add(novaVaga(i));
        }
    }
    public void registrarTicket(){

    }

}
