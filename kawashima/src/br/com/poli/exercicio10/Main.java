package br.com.poli.exercicio10;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
 Scanner entrada = new Scanner(System.in);
   int num1,suc;
   System.out.println("digite um numero inteiro");
 num1= entrada.nextInt();
 suc = num1+1;
 System.out.println("o sucessor deste numero e"+suc);
entrada.close();



}
}
