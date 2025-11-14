//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
package SixPractise;

public class Main {
    public static void main(String[] args) {
        MathCalculable mc1 = new MathFunc(); // правильно

        double powerResult = mc1.power(2, 3); // 8.0
        System.out.println("2^3 = " + powerResult);

        ComplexNumber complexNumber = new ComplexNumber(3, 4);
        double modulusResult = mc1.modulus(complexNumber); // 5.0
        System.out.println("Modulus of (3 + 4i) = " + modulusResult);

        double piValue = mc1.getPi(); // 3.141592653589793
        System.out.println("Value of PI = " + piValue);

        double circumference = ((MathFunc) mc1).calculateCircumference(5);
        System.out.println("Circumference of circle with radius 5 = " + circumference); // 31.41592653589793

        // Ошибка: MathCalculable mc2 = new MathCalculable(); // запрещено
    }
}