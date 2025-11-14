package SixPractise;

public class MathFunc implements MathCalculable {
    @Override
    public double power(double base, int exponent) {
        return Math.pow(base, exponent);
    }

    @Override
    public double modulus(ComplexNumber complex) {
        return Math.sqrt(Math.pow(complex.getReal(), 2) + Math.pow(complex.getImaginary(), 2));
    }

    @Override
    public double getPi() {
        return Math.PI;
    }

    public double calculateCircumference(double radius) {
        return 2 * getPi() * radius;
    }
}

