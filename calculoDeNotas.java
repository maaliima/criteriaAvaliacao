// Matheus Lima de Santana - RA: 00357187


import java.util.Scanner;

public class calculoDeNotas {
    public static void main(String[] args) {
       
        Scanner ler = new Scanner(System.in);

        System.out.println("Avaliador de Criterio");

        System.out.print("Digite a nota A1: ");
        float nota1 = ler.nextFloat();

        System.out.print("Digite a nota A2: ");
        float nota2 = ler.nextFloat();

        System.out.print("Digite a nota A3: ");
        float nota3 = ler.nextFloat();

        System.out.print("Digite a nota A4: ");
        float nota4 = ler.nextFloat();

        criterioAvaliacao avaliacao = new criterioAvaliacao(nota1, nota2, nota3, nota4);
        avaliacao.exibirResultado();

        ler.close();
    }
}