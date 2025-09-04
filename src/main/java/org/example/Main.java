package org.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws Biogerador.GeradorCheioException {
        ArrayList<Biocombustivel> combustiveis = new ArrayList<>();
        combustiveis.add(new CanaAcucar(2000));
        combustiveis.add(new Beterraba(3000));
        combustiveis.add(new Milho(1500));
        combustiveis.add(new Beterraba(3500));
        combustiveis.add(new Beterraba(2000));

        Biogerador biogerador = new Biogerador();

        for(Biocombustivel combustivel : combustiveis){ //combustivel é uma variável do tipo Biocombustivel e vai percorrer o array combustiveis
            try{
                biogerador.carregar(combustivel);
            }catch (Biogerador.GeradorCheioException e){
                System.out.println(e.getMessage());
            }
        }

        System.out.println("Potência gerada no gerador " + biogerador.getPotenciaAtual());
        System.out.println("Carga atual do gerador: " + biogerador.getCargaAtual());
    }
}