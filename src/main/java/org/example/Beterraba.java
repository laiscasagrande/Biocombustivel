package org.example;

public class Beterraba extends Biocombustivel{
   float quilogramas;

   Beterraba(float quilogramas){
       this.quilogramas = quilogramas;
   }

   @Override
    public float processar(){
       return quilogramas * 3.5;
   }
}
