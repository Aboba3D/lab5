package lab5;

public class ex3 {
    public static void main(String[] args) {
        IntPair a = new IntPair();
        IntPair b = new IntPair(10);
        IntPair c = new IntPair(20, 30);

        System.out.println("a: " + a);
        System.out.println("b: " + b);
        System.out.println("cv: " + c);
    }
}

class IntPair {
    private int first;
    private int second;

    public IntPair() {
        this.first = 0;
        this.second = 0;
    }

    public IntPair(int value) {
        this.first = value;
        this.second = value;
    }

    public IntPair(int first, int second) {
        this.first = first;
        this.second = second;
    }

    @Override
    public String toString() {
        return "(" + first + ", " + second + ")";
    }
}