package com.example.logica;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
Scanner Ler = new Scanner(System.in);

        double Nota1, Nota2, Nota3, Nota4, MediaFinal;

        System.out.println("Qual a nota do primeiro bimestre?");
        Nota1 = Ler.nextDouble();

        System.out.println("Qual a nota do segundo bimestre?");
        Nota2 = Ler.nextDouble();

        System.out.println("Qual a nota do terceiro bimestre?");
        Nota3 = Ler.nextDouble();

        System.out.println("Qual a nota do quarto bimestre?");
        Nota4 = Ler.nextDouble();

        MediaFinal = (Nota1 + Nota2 + Nota3 + Nota4)/4;

        if (MediaFinal < 5) {
            System.out.println("O aluno está REPROVADO com média "+MediaFinal);
        } else if (MediaFinal > 7) {
            System.out.println("O aluno está APROVADO com média "+MediaFinal);
        } else {
            System.out.println("O Aluno está em RECUPERAÇÂO com média "+MediaFinal);
        }    }
}