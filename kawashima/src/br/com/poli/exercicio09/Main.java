package br.com.poli.exercicio09;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
 Scanner entrada = new Scanner(System.in);
   Double raio,area,peri;

   System.out.println("qual o valor do raio?");
raio = entrada.nextDouble();
area=(3.14*(raio*raio));
peri=((2*3.14)*raio);
System.out.println("o valor da area e igual a"+area);
System.out.println("o perimetro e"+peri);
entrada.close();
    }



}