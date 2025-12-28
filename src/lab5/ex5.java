package lab5;

public class ex5 {
    public static void main(String[] args) {
        LimitedValue obja = new LimitedValue();
        LimitedValue objb = new LimitedValue(50);
        LimitedValue objc = new LimitedValue(150);

        System.out.println("obja: " + obja.getValue());
        System.out.println("objb: " + objb.getValue());
        System.out.println("objcc: " + objc.getValue());

        obja.setValue(75);
        objb.setValue(120);
        objc.setValue();

        System.out.println("\nПосле изменения:");
        System.out.println("obja: " + obja.getValue());
        System.out.println("objv: " + objb.getValue());
        System.out.println("objc: " + objc.getValue());
    }
}

class LimitedValue {
    private int value;

    public LimitedValue() {
        setValue();
    }

    public LimitedValue(int value) {
        setValue(value);
    }

    public void setValue() {
        this.value = 0;
    }

    public void setValue(int value) {
        if (value > 100) {
            this.value = 100;
        } else {
            this.value = value;
        }
    }

    public int getValue() {
        return value;
    }
}