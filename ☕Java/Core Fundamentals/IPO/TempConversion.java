/*
    Directions:
    Write a program that reads a Celsius degree in a double value from the console, then converts it to Fahrenheit, and displays the result.
    The formula for the conversion is as follows: fahrenheit = (9 / 5) * celsius + 32
    HINT: In Java, 9 / 5 is 1, but 9.0 / 5 is 1.8

    Sample Run:
    Enter a degree in Celsius: 43.5 [ENTER]
    43.5 Celsius is 110.3 Fahrenheit
*/

import java.util.Scanner; // import Scanner from java.util package

public class TempConversion {
    public static void main(String[] args) {
        // Create a Scanner object
        Scanner input = new Scanner(System.in);

        // Prompt the user to enter the temperature (in Celsius)
        System.out.print("Enter a degree in Celsius: ");
        double celsius = input.nextDouble();

        // Compute the temperature conversion to Fahrenheit
        double fahrenheit = (9.0 / 5) * celsius + 32;

        // Display the output
        System.out.println(celsius + " Celsius is " + fahrenheit + " Fahrenheit");

        // Close the input Scanner object (to get compiler to stop screaming)
        input.close();
    }
}
