//4. Você foi contratado para automatizar um treino de Fórmula 1. As regras estabelecidas pela
//direção da provas são simples:
//“No máximo 5 carros das 7 escuderias[equipe] (Cada escuderia tem 2 carros diferentes,
//portanto, 14 carros no total) presentes podem entrar na pista simultaneamente, mas apenas
//um carro de cada equipe. O segundo carro deve ficar à espera, caso um companheiro de
//equipe já esteja na pista. Cada piloto deve dar 3 voltas na pista. O tempo de cada volta deverá
//ser exibido e a volta mais rápida de cada piloto deve ser armazenada para, ao final, exibir o
//grid de largada, ordenado do menor tempo para o maior.”

package controller;

import java.util.concurrent.Semaphore;
import java.text.DecimalFormat;

public class Thread04_Escuderia extends Thread {

    private Semaphore semaforo;
    private int escuderia;
    private static double vetorTempos[];
    DecimalFormat f = new DecimalFormat("#.00");

    public Thread04_Escuderia(int escuderia, Semaphore semaforo, double[] vetorTempos) {
        this.escuderia = escuderia;
        this.semaforo = semaforo;
        this.vetorTempos = vetorTempos;
    }

    public void run() {
        Pista();
    }

    private void Pista() {
        Semaphore semaforoDaEquipe = new Semaphore(1);
        for (int carro = 1; carro <= 2; carro++) {
            Thread04_Carros t = new Thread04_Carros(escuderia, carro, this.semaforo, semaforoDaEquipe, vetorTempos);
            t.start();
        }
    }
}

