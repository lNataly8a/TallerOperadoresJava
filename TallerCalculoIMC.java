package OperadoresLogicos.Talleres;

import java.util.Scanner;

public class TallerCalculoIMC {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Por favor ingrese su peso en Kg: ");
        double peso = scanner.nextDouble();
        System.out.println("Por favor ingrese su altura en M: ");
        double altura = scanner.nextDouble();
        double resultado = peso/Math.pow(altura, 2);
        int resultadoInt = (int) resultado;
        System.out.println("Su IMC es: " + resultadoInt);
        System.out.printf("Su IMC con decimales es: %.2f%n", resultado);
        scanner.close();
    }
}
