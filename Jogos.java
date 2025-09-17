package com.mycompany.jogosfavoritos;

import java.util.Scanner;

public class Jogos {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Escolha um jogo:");
            System.out.println("1 - Minecraft");
            System.out.println("2 - FIFA");
            System.out.println("3 - Fortnite");
            System.out.println("4 - Call of Duty");
            System.out.println("5 - The Sims");
            System.out.print("Digite um número de 1 a 5: ");

            int numero = sc.nextInt();

            switch (numero) {
                case 1 -> System.out.println("Minecraft");
                case 2 -> System.out.println("FIFA");
                case 3 -> System.out.println("Fortnite");
                case 4 -> System.out.println("Call of Duty");
                case 5 -> System.out.println("The Sims");
                default -> System.out.println("Jogo não encontrado");
            }
        } catch (Exception e) {
            System.out.println("Entrada inválida. Por favor, digite um número inteiro de 1 a 5.");
        }
    }
}
