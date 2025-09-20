package controller;

import java.text.DecimalFormat;
import java.util.concurrent.Semaphore;

public class Thread04_Carros extends Thread {

    private Semaphore semaforoPista;
    private Semaphore semaforoEquipe;
    private static double vetorTempos[];
    private static int i = 0;
    private static int carrosFinalizados = 0;
    private static Semaphore semaforoControle = new Semaphore(1);
    private int escuderia;
    private int carro;
    DecimalFormat f = new DecimalFormat("#0.00");

    public Thread04_Carros(int escuderia, int carro, Semaphore semaforoPista, Semaphore semaforoEquipe, double[] vetorTempos) {
        this.vetorTempos = vetorTempos;
        this.carro = carro;
        this.escuderia = escuderia;
        this.semaforoPista = semaforoPista;
        this.semaforoEquipe = semaforoEquipe;
    }

    public void run() {
        try {
            semaforoEquipe.acquire();
            semaforoPista.acquire();
            Voltas();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            semaforoPista.release();
            semaforoEquipe.release();
            try {
                semaforoControle.acquire();
                carrosFinalizados++;
                if (carrosFinalizados == 14) {
                    System.out.println("Todos os carros finalizaram!");
                    Ordernar();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                semaforoControle.release();
            }
        }
    }

    public void Voltas() {
        double maisRapida = Double.MAX_VALUE;
        for (int volta = 1; volta <= 3; volta++) {
            System.out.println("Piloto (ESCUDERIA/CARRO) " + escuderia + "/" + carro + " iniciando a " + volta + "ª volta.");
            
            int tempoDaVolta = (int) ((Math.random() * 2001) + 1000);
            try {
                sleep(tempoDaVolta);
            } catch (Exception e) {
                e.printStackTrace();
            }
            double tempoVoltaSegundos = tempoDaVolta / 1000.0;
            System.out.println("Piloto (ESCUDERIA/CARRO) " + escuderia + "/" + carro + " completou a " + volta + "ª volta | TEMPO DA VOLTA: " + f.format(tempoVoltaSegundos) + "s. ");
            if (tempoVoltaSegundos < maisRapida) {
                maisRapida = tempoVoltaSegundos;
            }
        }
        
        try {
            semaforoControle.acquire();
            vetorTempos[i] = maisRapida;
            i++;
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            semaforoControle.release();
        }
    }

    public void Ordernar() {
        int tamanho = vetorTempos.length;
        for (int i = 0; i < tamanho - 1; i++) {
            for (int j = 0; j < tamanho - i - 1; j++) {
                if (vetorTempos[j] > vetorTempos[j + 1]) {
                    double aux = vetorTempos[j];
                    vetorTempos[j] = vetorTempos[j + 1];
                    vetorTempos[j + 1] = aux;
                }
            }
        }
        System.out.println("RANKING TEMPO");
        for (int i = 0; i < tamanho; i++) {
            if(vetorTempos[i] > 0) {
                 System.out.println((i + 1) + "º. " + f.format(vetorTempos[i]) + "s.");
            }
        }
    }
}

