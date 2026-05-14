package br.com.poli.exercicio03;
import java.util.Scanner;
public class Main { 
    public static void main(String[] args) {
    Scanner entrada = new Scanner (System.in);
    Double valor1, valor2;
    System.out.println("digite o valor");
    valor1 = entrada.nextDouble();
    valor2 = (valor1*0.1)+valor1;
    System.out.println("o valor com acrescimo e"+valor2);
    entrada.close();
}
}