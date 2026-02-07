public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int square(int a) {
        return multiply(a, a);
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        int result1 = calc.multiply(3, 4);
        int result2 = calc.multiply(5, 7);
        int sum1 = calc.add(result1, result2);
        int finalResult1 = calc.square(sum1);

        System.out.println("(3 * 4 + 5 * 7)^2 = " + finalResult1);

        int sum2 = calc.add(4, 7);
        int square1 = calc.square(sum2);
        int sum3 = calc.add(8, 3);
        int square2 = calc.square(sum3);
        int finalResult2 = calc.add(square1, square2);

        System.out.println("(4 + 7)^2 + (8 + 3)^2 = " + finalResult2);
    }
}