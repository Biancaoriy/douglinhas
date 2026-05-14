package br.com.poli.exercicio04;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
Scanner entrada = new Scanner(System.in);

        double salario,prestacao;
        System.out.println("qual o valor do salario?");
        salario = entrada.nextDouble();
        System.out.println("qual o valor da prestacao?"); 
        prestacao = entrada.nextDouble();
        if (prestacao > salario*0.2) { 
        System.out.println("nao podera ser concedido");
        } else {
        System.out.println("pode ser concedido");
        }
         entrada.close();

        }
    }