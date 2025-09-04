package org.example;
import java.util.Random;

public class Biocombustivel {
    private float quilogramas = 1000;
    Random geradorAleatorio = new Random();
    int n = geradorAleatorio.nextInt(1, 3);

    Biocombustivel(float quilogramas){
        this.quilogramas = quilogramas;
    }

    public Biocombustivel() {
    }

    public float processar(){
        return n * quilogramas;
    }
}
