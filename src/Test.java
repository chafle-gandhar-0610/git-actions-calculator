public class Test {
    public static void main(String[] args) {
        assert Math.abs(Main.calculate(3.76f, 9.12f, '*') - 34.2912f) < 0.0001f : "Multiply failed";
        assert Math.abs(Main.calculate(3.76f, 9.12f, '/') - 0.4122807f) < 0.0001f : "Divide failed";
        assert Math.abs(Main.calculate(3.76f, 9.12f, '-') - (-5.36f)) < 0.0001f : "Subtract failed";
        assert Math.abs(Main.calculate(3.76f, 9.12f, '+') - 12.88f) < 0.0001f : "Add failed";
    }
}