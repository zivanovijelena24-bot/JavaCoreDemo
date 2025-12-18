package six.loop;

import java.util.Scanner;

public class DeadForLoopDemo {
    static void main(String[] args) {
        int tajniBroj = 23;
        for (; ; ) {
            System.out.println();
            System.out.println("Unesi broj");
            int unosKorisnika = new Scanner(System.in).nextInt();
            int razlika = unosKorisnika - tajniBroj;
            if (razlika == 0) {
                System.out.println("Unijeli ste magican broj");
                break;
            } else if (razlika <= 5) {
                System.out.println("Jako ste blizu..ali niste jos uvijek pogodili");
            } else if (razlika <=10) {
                    System.out.println("Blizu ste..ali niste jos uvijek pogodili");
                } else {
                    System.out.println("Niste pogodili..");
            }
        }

    }
}
