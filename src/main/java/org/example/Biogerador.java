package org.example;

public class Biogerador {
    //atributos
    private float potenciaAtual;
    private float cargaAtual;
    private float cargaMaxima;

    //construtor
    Biogerador() {
        this.potenciaAtual = 0;
        this.cargaAtual = 0;
        this.cargaMaxima = 5;
    }

    //métodos setters
    public void setPotenciaAtual(float potenciaAtual){
        this.potenciaAtual = potenciaAtual;
    }

    public void setCargaAtual(float cargaAtual){
        this.cargaAtual = cargaAtual;
    }

    public void setCargaMaxima(float cargaMaxima){
        this.cargaMaxima = cargaMaxima;
    }

    //métodos getters
    public float getPotenciaAtual(){
        return this.potenciaAtual;
    }

    public float getCargaAtual(){
        return this.cargaAtual;
    }

    public float getCargaMaxima(){
        return this.cargaMaxima;
    }

    void carregar(Biocombustivel b) throws GeradorCheioException {
        if (this.cargaAtual > this.cargaMaxima){
            throw new GeradorCheioException("O biogerador já está cheio!");
        }

        double energiaProcessada = b.processar();

        double potenciaGerada = energiaProcessada * 2.36;

        potenciaAtual += potenciaGerada;

        cargaAtual ++;
    }

    public class GeradorCheioException extends Exception{
        public GeradorCheioException(String mensagem){
            super(mensagem);
        }
    }


}
