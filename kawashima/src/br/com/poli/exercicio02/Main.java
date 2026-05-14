package br.com.poli.exercicio02;

import java.util.Scanner;

public class Main { 
   public static void main(String[] args) {
  Double nota1,nota2,nota3,media;
  Scanner entrada = new Scanner(System.in);
  System.out.println("qual o valor da primeira nota");
  nota1 = entrada.nextDouble();
  System.out.println("qual o valor da segunda nota");
  nota2 = entrada.nextDouble();
  System.out.println("qual o valor da terceira nota");
  nota3 = entrada.nextDouble();
  media = (nota1*2+nota2*3+nota3*5)/10;
  System.out.println("a media do aluno e"+media);
  

   }





}

