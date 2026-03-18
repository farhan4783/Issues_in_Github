public class Calculator {
    private double num1;
    private double num2;

    // Constructor
    public Calculator(double num1, double num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    // Default constructor
    public Calculator() {
        this(0, 0);
    }

    // Arithmetic methods
    public double add() {
        return num1 + num2;
    }

    public double subtract() {
        return num1 - num2;
    }

    public double multiply() {
        return num1 * num2;
    }

    public double divide() {
        if (num2 != 0) {
            return num1 / num2;
        } else {
            throw new ArithmeticException("Cannot divide by zero!");
        }
    }

    // Setters
    public void setNum1(double num1) {
        this.num1 = num1;
    }

    public void setNum2(double num2) {
        this.num2 = num2;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator(10, 5);
        System.out.println("Addition: " + calc.add());        // 15.0
        System.out.println("Subtraction: " + calc.subtract()); // 5.0
        System.out.println("Multiplication: " + calc.multiply()); // 50.0
        System.out.println("Division: " + calc.divide());     // 2.0
        
        calc.setNum1(20);
        calc.setNum2(0);
        try {
            System.out.println("Divide by zero: " + calc.divide());
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
