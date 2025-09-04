package org.example;

public class CanaAcucar extends Biocombustivel{
    float quilogramas;

    CanaAcucar(float quilogramas){
        super(quilogramas); //chama quilogramas do construtor da classe mãe
    }

    @Override
    public float processar(){
        return (float) (quilogramas * 3.5);
    }
}
