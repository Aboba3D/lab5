package lab5;

public class ex6 {
    public static void main(String[] args) {
        MinMax objA = new MinMax();
        MinMax objB = new MinMax(10);
        MinMax objC = new MinMax(30, 20);

        System.out.print("obja: ");
        objA.display();
        System.out.print("objB: ");
        objB.display();
        System.out.print("objC: ");
        objC.display();

        objA.setValues(15);
        objB.setValues(25, 5);
        objC.setValues(100, 200, 150);

        System.out.println("\nПосле изменения:");
        System.out.print("objA: ");
        objA.display();
        System.out.print("objB: ");
        objB.display();
        System.out.print("objC: ");
        objC.display();
    }
}

class MinMax {
    private int max;
    private int min;

    public MinMax() {
        this.max = 0;
        this.min = 0;
    }

    public MinMax(int value) {
        this.max = value;
        this.min = value;
    }

    public MinMax(int a, int b) {
        setValues(a, b);
    }

    public void setValues(int... values) {
        if (values.length == 0) {
            this.max = 0;
            this.min = 0;
            return;
        }

        int tempMax = values[0];
        int tempMin = values[0];

        for (int i = 1; i < values.length; i++) {
            if (values[i] > tempMax) {
                tempMax = values[i];
            }
            if (values[i] < tempMin) {
                tempMin = values[i];
            }
        }

        this.max = Math.max(tempMax, this.max);
        this.min = Math.min(tempMin, this.min);

        if (this.max < this.min) {
            int temp = this.max;
            this.max = this.min;
            this.min = temp;
        }
    }

    public void display() {
        System.out.println("min = " + min + ", max = " + max);
    }
}