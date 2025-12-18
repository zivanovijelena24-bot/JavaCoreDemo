package six.loop;

import java.util.Scanner;

public class WhileDeadLoopDemo {
    static void main(String[] args) {
        int tajniBroj = 23;
        while (true) {
            System.out.println();
            System.out.println("Unesi broj");
            int uneseniBroj = new Scanner(System.in).nextInt();
            if (uneseniBroj == tajniBroj) {
                System.out.println("Unijeli ste magicni broj");
                break;
            } else {
                System.out.println("Niste pogodili, pokusajte ponovo..");
            }
        }

    }
}
