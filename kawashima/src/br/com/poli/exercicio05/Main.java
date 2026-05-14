package br.com.poli.exercicio05;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
Scanner entrada = new Scanner(System.in);
 int numero1;
  System.out.println("digite o numero");
 numero1=entrada.nextInt();

 if (numero1 < 20) {
    System.out.println("seu numero e menor que 20");
 } else {
    if (numero1 == 20) {
        System.out.println("seu numero e igual a 20");
    } else {
        System.out.println("seu numero e maior que 20");
    }
 }
 entrada.close();
}
}