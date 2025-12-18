package six._switch;

import java.util.Scanner;

import static java.lang.System.*;

public class SwitchDemo2 {
    static void main(String[] args) {
        out.println("Unesite redni broj mjeseca:");
        int redniBrojMjeseca = new Scanner(in).nextInt();
        out.println("Unesite i godinu: ");
        int godina = new Scanner(in).nextInt();
        int brojDana = switch (redniBrojMjeseca) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> {
                boolean prestupna = (godina % 4 == 0 && godina % 100 != 0) || (godina % 400 == 0);
                yield prestupna ? 29 : 28;
            }
            default -> {
                yield 0;
            }
        };
        System.out.println("Za uneseni mjesec" + redniBrojMjeseca + "i godinu" + godina + "broj dana je jednak = " + brojDana);


    }
}
