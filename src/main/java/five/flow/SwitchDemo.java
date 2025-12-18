package five.flow;

import java.util.Scanner;

public class SwitchDemo {
    static void main(String[] args) {
        System.out.println("Unesite redni broj dana u sedmici za koji zelite saznati ime na Njemackom");
        int weekDayNumber = new Scanner(System.in).nextInt();
        String dayName;
        switch (weekDayNumber) {
            case 1:
                dayName = "Montag";
                break;
            case 2:
                dayName = "Dienstag";
                break;
            case 3:
                dayName = "Mittwoch";
                break;
            case 4:
                dayName = "Donnerstag";
                break;
            case 5:
                dayName = "Freitag";
                break;
            case 6:
                dayName = "Samstag";
                break;
            case 7:
                dayName = "Sonntag";
                break;
            default:
                dayName = "Sedmica ima 7 dana i unesi broj izmedju 1 i 7";
                break;

        }
        System.out.println(dayName);

    }
}
