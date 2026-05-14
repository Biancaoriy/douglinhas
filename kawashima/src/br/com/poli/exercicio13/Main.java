package br.com.poli.exercicio13;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
 Scanner entrada = new Scanner(System.in);
 int num1;
 System.out.println("coloque o numero desejado");
num1 = entrada.nextInt();
if (num1 % 2 == 0) {
    System.out.println("seu numero e par");
} else {
    System.out.println("seu numero e impar");
}
entrada.close();





    }
}
