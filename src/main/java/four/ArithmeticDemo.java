package four;

import java.util.Scanner;

public class ArithmeticDemo {
    static void main(String[] args) {
        System.out.println("Dobro Dosli u nas sistem..");
        System.out.println("Unesite prvi broj:");
        int number1 = new Scanner(System.in).nextInt();
        System.out.println("Unesite drugi broj:");
        int number2 = new Scanner(System.in).nextInt();

        int suma = number1 + number2;
        System.out.println("Suma = " + suma);
        int razlika = number1 - number2;
        System.out.println("Razlika = " + razlika);
        int multiplication = number1 * number2;
        System.out.println("Proizvod = " + multiplication);
        int division = number1 / number2;
        System.out.println("Rezultat dijeljenja = " + division);
        int remainder = number1 % number2;
        System.out.println("Ostatak od dijeljenja = " + remainder);

    }
}
