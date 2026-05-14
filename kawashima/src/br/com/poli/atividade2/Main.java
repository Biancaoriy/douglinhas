package br.com.poli.atividade2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
Scanner entrada = new Scanner(System.in);
int idade;
 System.out.println("informe a sua idade");
 idade = entrada.nextInt();
  if (idade >= 18) { System.out.println("maior de idade");
  } else {
    System.out.println("menor de idade");

  }
    }
}
