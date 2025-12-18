package five.array;

public class MultiDimArrayDemo {
    static void main(String[] args) {
        String[] names = new String[3];
        names[0] = "Milica";
        names[1] = "Jelena";
        names[2] = "Almedina";

        String[] names2 = {"Milica", "Jelena", "Almedina"};
        char slovo = 'w';
        String[][] array = {
                {"Frau", "Frau", "Frau"},
                {"Milica", "Jelena", "Almedina"}
        };

        System.out.println(array[0][1] + " " + array[1][1]);
        System.out.println(array[0][0] + " " + array[1][0]);
        System.out.println(array.length); // 2
        System.out.println(array[0].length); // 3
        System.out.println(array[1].length); // 3
        System.out.println(array[0][2] + " " + array[1][2]);


    }


}
