import java.util.Scanner;

// Convert a temperature from Fahrenheit to Celsius
class FahrenheitToCelsius {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter temperature in Fahrenheit: ");
        double fahrenheit = input.nextDouble();

        // Apply the Fahrenheit to Celsius formula
        double celsiusResult = (fahrenheit - 32) * 5.0 / 9.0;

        System.out.println("The " + fahrenheit + " fahrenheit is " + celsiusResult + " celsius");

        input.close();
    }
}
