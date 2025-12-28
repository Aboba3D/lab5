package lab5;

public class ex4 {
    public static void main(String[] args) {
        CharIntPair a = new CharIntPair(65, 'a');
        CharIntPair b = new CharIntPair(65.1267);

        System.out.println("a: " + a);
        System.out.println("b: " + b);
    }
}

class CharIntPair {
    private char simvol;
    private int number;

    public CharIntPair(int number, char simvol) {
        this.simvol = simvol;
        this.number = number;
    }

    public CharIntPair(double value) {
        int intPart = (int) value;
        this.simvol = (char) intPart;

        double fractionalPart = value - intPart;
        this.number = (int) (fractionalPart * 100);
    }

    public String toString() {
        return "Символ: '" + simvol + "' (код " + (int) simvol + "), Число: " + number;
    }
}