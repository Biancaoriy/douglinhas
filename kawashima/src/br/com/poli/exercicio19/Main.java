package br.com.poli.exercicio19;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int matricula;
 double nota1, nota2 , nota3,mee, media;
 System.err.println("Digite a sua Matricula");
 matricula = entrada.nextInt();
 System.out.println("Digite sua media de exercicios");
 mee = entrada.nextDouble();
 System.out.println("Digite a sua primeira nota");
nota1 = entrada.nextDouble();
System.out.println("Digite a sua segunda nota");
nota2 = entrada.nextDouble();
System.out.println("Digite a sua terceira nota");
nota3 = entrada.nextDouble();
media = (nota1 + (nota2*2)*(nota3*3)+mee)/7;

if (media >= 9.0) {
    System.out.println(" A ; aprovado");
     } else { 
         if (media >=7.5 && media <=9.0) {
            System.out.println(" B ; aprovado");
         } else {
            if (media >=6.0 && media <= 7.5) {
                System.out.println(" C ; aprovado");
            } else { 
                if (media >=4.0 && media <=6.0) {
                    System.out.println(" D ; recuperacao");
                } else { 
                    if (media < 4.0) {
                        System.out.println(" E ; reprovado");
                    }
                }
            }
         }
}
 entrada.close();
}
}