public class Main {
    public static float calculate (float a, float b, char s) {
        switch (s) {
            case '+':
                return a + b;
            case '-':
                return a - b;
            case '*':
                return a * b;
            case '/':
                return a / b;
            default:
                return a;
        }
    }

    // public static void main (String[] args) {
    //     System.out.println(calculate(3.76f, 9.12f, '*'));
    //     System.out.println(calculate(3.76f, 9.12f, '/'));
    //     System.out.println(calculate(3.76f, 9.12f, '-'));
    //     System.out.println(calculate(3.76f, 9.12f, '+'));
    // }
}