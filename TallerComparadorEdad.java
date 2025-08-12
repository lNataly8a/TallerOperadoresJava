package OperadoresLogicos.Talleres;

import java.util.Scanner;

public class TallerComparadorEdad {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Por favor ingrese la edad de Pepito: ");
        int edad1 = scanner.nextInt();
        System.out.println("Por favor ingrese la edad de Juan: ");
        int edad2 = scanner.nextInt();
        boolean mayor = edad1 > edad2;
        boolean menor = edad1 < edad2;
        boolean mismaEdad = edad1 == edad2;
        System.out.println("Pepito es mayor que Juan: " + mayor);
        System.out.println("Pepito es menor que Juan: " + menor);
        System.out.println("Pepito tiene la misma edad que Juan: " + mismaEdad);
        scanner.close();
    }
}
