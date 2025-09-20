package view;

import java.util.concurrent.Semaphore;
import controller.Thread04_Escuderia;
import java.text.DecimalFormat;

public class Thread04 {

    public static void main(String[] args) {
        
        double vetorTempos[] = new double[14];
        Semaphore semaforo = new Semaphore(5);
        for (int escuderia = 1; escuderia <= 7; escuderia++) {
            Thread04_Escuderia t = new Thread04_Escuderia(escuderia, semaforo, vetorTempos);
            t.start();
        }

    }

}