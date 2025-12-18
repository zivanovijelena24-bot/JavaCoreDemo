package three;
public class CelobrojniTipoviDemo {
    static void main(String[] args) {
        byte  firstNumber = 127;
        System.out.println("Deklarisao si varijablu = " + firstNumber);
        short  shortNumber = 32_767;
        System.out.println("Short number:" + shortNumber);
        int thirdNumber = 127;
        System.out.println("Integer = " + thirdNumber);
        long longNumber = thirdNumber;
        int intNumber =(int) longNumber;
        System.out.println(intNumber);

        long longNumber2 = 34;
        long longNumber3 = 34L;


    }
}
