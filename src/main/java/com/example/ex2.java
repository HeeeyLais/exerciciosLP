package com.example;

import java.util.Scanner;

public class ex2 {
    public static void main(String[] args) {
         Scanner Ler = new Scanner(System.in);
        int nota;

    System.out.println("Digite a nota do aluno:");
    nota = Ler.nextInt();

    if (nota <4) {
        System.out.println("Classificação: INSUFICIENTE");
    } else if (nota>=4 && nota<=6)  {
        System.out.println("Classificação: REGULAR");
    } else if (nota == 7 && nota==8) {
        System.out.println("Classificação: BOM");
    } else {
        System.out.println("Classificação: EXCELENTE");
    }
}
}