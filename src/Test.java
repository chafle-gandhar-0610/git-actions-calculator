public class Test {
    public static void main(String[] args) {
        assert Main.calculate(3.76f, 9.12f, '*') == 34.2912: "Multiply failed";
        assert Main.calculate(3.76f, 9.12f, '/') == 0.4122807: "Division failed";
        assert Main.calculate(3.76f, 9.12f, '-') == -5.3599997: "Substraction failed";
        assert Main.calculate(3.76f, 9.12f, '+') == 12.88: "Addition failed";
    }
}