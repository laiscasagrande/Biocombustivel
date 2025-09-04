package org.example;

public class Beterraba extends Biocombustivel{
   float quilogramas;

   Beterraba(float quilogramas){
       super(quilogramas);
   }

   @Override
    public float processar(){
       return (float) ((quilogramas * 1.2) + 10000);
   }
}
