package br.com.poli.exercicio07;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
    Double ms,km;
    System.out.println("digite o valor da velocidade");
ms=entrada.nextDouble();
km=ms*3.6;
System.out.println("o valor em km e"+km);
entrada.close();

}
}
