package lab5;

import java.util.Scanner;

public class ex1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите символ: ");
        String input = in.nextLine();

        if (input.length() > 0) {
            CharClass obj = new CharClass();
            obj.setChar(input.charAt(0));
            System.out.println("Код символа: " + obj.getCharCode());
            obj.printCharAndCode();
        } else {
            System.out.println("Вы не ввели символ!");
        }

        in.close();
    }
}

class CharClass {
    private char simvol;

    public void setChar(char symbol) {
        this.simvol = symbol;
    }

    public int getCharCode() {
        return (int) simvol;
    }

    public void printCharAndCode() {
        System.out.println("Символ: " + simvol + ", Код: " + (int) simvol);
    }
}
