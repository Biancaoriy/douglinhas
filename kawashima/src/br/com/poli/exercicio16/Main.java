package br.com.poli.exercicio16;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
 Scanner entrada = new Scanner(System.in);
double km,preco,km1,litro;
System.out.println("digite a distancia da viagem");
km=entrada.nextDouble();
System.out.println("qual o valor de consumo do carro? (km1)");
km1=entrada.nextDouble();
litro = km/km1;
System.out.println("qual o preco por litro da gasolina");
preco=entrada.nextDouble();
System.out.println("o valor gasto de gasolina e: "+litro);


entrada.close();

    }
}
