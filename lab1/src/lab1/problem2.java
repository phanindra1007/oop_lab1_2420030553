package lab1;
import java.util.Scanner;
public class problem2 {

	public static void main(String[] args) {
		 Scanner scanner = new Scanner(System.in);
	        
	        System.out.print("Enter temperature in Fahrenheit: ");
	        double temperatureFahrenheit = scanner.nextDouble();
	        
	        double temperatureCelsius = (temperatureFahrenheit - 32) * 5 / 9;
	        
	        System.out.println("The temperature in Celsius is: " + temperatureCelsius + "°C");
	        
	        scanner.close();
	}

}
