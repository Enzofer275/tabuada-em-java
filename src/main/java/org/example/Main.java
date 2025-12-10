package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numero = 0;
        boolean entradaValida = false;
    do {
        System.out.print("Insira um número inteiro que deseja multiplicar: ");
       String entrada = scanner.nextLine();
       try{
           numero = Integer.parseInt(entrada);
           entradaValida = true;

       } catch(NumberFormatException e) {
           System.out.println("Entrada inválida. Isso não e um número inteiro, tente novamente.");
           entradaValida = false;
       }

}while(!entradaValida);

        for(int i = 1; i <= 10; i++){
            int multiplicacao = numero * i;
            System.out.println(numero + " x " + i + " = " + multiplicacao);
        }

    }
}