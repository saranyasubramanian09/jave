class Calculator {

    void calculate(int a, int b) {
        System.out.println("Calculation");
    }
}

class Addition extends Calculator {

    void calculate(int a, int b) {
        System.out.println("Addition: " + (a + b));
    }
}

class Subtraction extends Calculator {

    void calculate(int a, int b) {
        System.out.println("Subtraction: " + (a - b));
    }
}

class Multiplication extends Calculator {

    void calculate(int a, int b) {
        System.out.println("Multiplication: " + (a * b));
    }
}

class Main {

    public static void main(String[] args) {

        Calculator obj;

        obj = new Addition();
        obj.calculate(20, 10);

        obj = new Subtraction();
        obj.calculate(20, 10);

        obj = new Multiplication();
        obj.calculate(20, 10);
    }
}