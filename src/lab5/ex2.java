package lab5;




import java.util.Scanner;

public class ex2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите первый символ: ");
        String input1 = in.nextLine();

        System.out.print("Введите второй символ: ");
        String input2 = in.nextLine();

        if (input1.length() > 0 && input2.length() > 0) {
            CharRange obj = new CharRange(input1.charAt(0), input2.charAt(0));
            System.out.print("Символы в диапазоне: ");
            obj.printRange();
        } else {
            System.out.println("Ошибка: нужно ввести два символа!");
        }

        in.close();
    }
}

class CharRange {
    private char start;
    private char end;

    public CharRange(char start, char end) {
        this.start = start;
        this.end = end;
    }

    public void printRange() {
        if (start > end) {
            for (int i = start; i >= end; i--) {
                System.out.print((char) i + " ");
            }
        } else {
            for (int i = start; i <= end; i++) {
                System.out.print((char) i + " ");
            }
        }
        System.out.println();
    }
}