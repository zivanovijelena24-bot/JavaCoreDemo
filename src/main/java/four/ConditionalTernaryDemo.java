package four;

import java.util.Scanner;

public class ConditionalTernaryDemo {
    static void main(String[] args) {
        System.out.println("Koliko je 2 + 2 ?");
        int result = new Scanner(System.in).nextInt();
        boolean uslovTacnosti = result == 4;
        String message = uslovTacnosti ? "Tacno" : "Netacno";
        System.out.println(message);
    }
}
