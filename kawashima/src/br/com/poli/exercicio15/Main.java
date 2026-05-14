package br.com.poli.exercicio15;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
 Scanner entrada = new Scanner(System.in);
 double fah,cel;
 System.out.println("digite a temperatura em fahrenheit");
 fah = entrada.nextDouble();
 cel = ((fah - 32) * (5/9));
 System.out.println("a temperatura em celcius e igual a: "+cel);

 entrada.close();

}
}