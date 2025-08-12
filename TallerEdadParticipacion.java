package OperadoresLogicos.Talleres;

import java.util.Scanner;

public class TallerEdadParticipacion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Por favor ingrese la primera edad: ");
        int edad1 = scanner.nextInt();
        System.out.println("Por favor ingrese la segunda edad: ");
        int edad2 = scanner.nextInt();
        boolean mayores = (edad1 > 18) && (edad2 > 18);
        boolean menores = (edad1 < 30) && (edad2 < 30);
        boolean algunoMayor = (edad1 > 50) || (edad2 > 50);
        System.out.println("Ambos son mayores de 18 años: " + mayores);
        System.out.println("Ambos son menores de 30 años: " + menores);
        System.out.println("Alguno es mayor de 50 años: " + algunoMayor);
        scanner.close();
    }
}
