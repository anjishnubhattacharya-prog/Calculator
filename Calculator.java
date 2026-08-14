abstract class Op { 
    double a, b; 
    void set(double x, double y) { a = x; b = y; }
    abstract double run(); 
}
class Add extends Op { double run() { return a + b; } }
class Sub extends Op { double run() { return a - b; } }
class Mul extends Op { double run() { return a * b; } }
class Div extends Op { double run() { return b == 0 ? 0 : a / b; } }

public class Calculator {
    static void test(Op op, double x, double y) {
        op.set(x, y);
        System.out.println("Result: " + op.run());
    }
    public static void main(String[] args) {
        test(new Add(), 10, 5);
        test(new Sub(), 10, 5);
        test(new Mul(), 10, 5);
        test(new Div(), 10, 5);
    }
}
