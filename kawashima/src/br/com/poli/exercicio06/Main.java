package br.com.poli.exercicio06;
import java.util.Scanner;
public class Main {
public static void main(String[] args) {

    Double xa,xb,ya,yb,dab;
    Scanner input = new Scanner(System.in);

    System.out.println("digite o valor do ponto A(x,y) ");
    xa = input.nextDouble();
    ya = input.nextDouble();
     System.out.println("digite o valor do ponto B(x,y) ");
    xb = input.nextDouble();
    yb= input.nextDouble();
    dab = ((xb-xa)*(xb-xa)) + ((yb-ya)*(yb-ya));
    dab = Math.sqrt(dab);
    System.out.println("a distancia entre os pontos A e B e"+dab);
    input.close();

}
}