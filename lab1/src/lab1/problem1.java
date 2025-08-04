package lab1;
import java.util.Scanner;
public class problem1 {

	public static void main(String[] args) {
		 Scanner scanner = new Scanner(System.in);
	        
	        System.out.print("Enter the morning shift earnings (in rupees): ");
	        double morningShiftEarnings = scanner.nextDouble();
	        
	        System.out.print("Enter the evening shift earnings (in rupees): ");
	        double eveningShiftEarnings = scanner.nextDouble();
	        
	        double totalDailyEarnings = morningShiftEarnings + eveningShiftEarnings;
	        
	        System.out.println("Total earnings for the day: ₹" + totalDailyEarnings);
	        
	        scanner.close();
	}

}
