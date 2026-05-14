package br.com.poli.exercicio08;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
   Double vol,alt,raio;
   System.out.println("qual o valor da altura?");
 alt = entrada.nextDouble();
 System.out.println("qual o raio?");
 raio=entrada.nextDouble();
 vol= (3.14*(raio*raio)*alt);
 System.out.println("o volume e"+ vol);
entrada.close();
}
}

