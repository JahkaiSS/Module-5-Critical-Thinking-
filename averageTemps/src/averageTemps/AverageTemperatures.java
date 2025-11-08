package averageTemps;
import java.util.Scanner;
import java.time.DayOfWeek;
import java.util.ArrayList;

public class AverageTemperatures {

	public static void main(String[] args) {
		ArrayList<String> daysOfWeek = new ArrayList<>();
		daysOfWeek.add("Monday");
		daysOfWeek.add("Tuesday");
		daysOfWeek.add("Wednesday");
		daysOfWeek.add("Thursday");
		daysOfWeek.add("Friday");
		daysOfWeek.add("Saturday");
		daysOfWeek.add("Sunday");
		ArrayList<Double> temperatures = new ArrayList<>();
		temperatures.add(64.5);
		temperatures.add(61.9);
		temperatures.add(49.0);
		temperatures.add(42.7);
		temperatures.add(51.1);
		temperatures.add(50.5);
		temperatures.add(48.8);
		
		Scanner scanner = new Scanner(System.in);
		String userDayOption = "";
		boolean running = true;
		while (running) {
			System.out.println("Enter a day of the week (Monday through Sunday)");
			userDayOption = scanner.nextLine();
			
			switch (userDayOption.toLowerCase()) {
				case "monday":
					System.out.println("Monday had a temperature of: " + temperatures.get(0) + " degrees Fahrenheit.");
					break;
				case "tuesday":
					System.out.println("Tuesday had a temperature of: " + temperatures.get(1) + " degrees Fahrenheit.");
					break;
				case "wednesday":
					System.out.println("Wednesday had a temperature of: " + temperatures.get(2) + " degrees Fahrenheit.");
					break;
				case "thursday":
					System.out.println("Thursday had a temperature of: " + temperatures.get(3) + " degrees Fahrenheit.");
					break;
				case "friday":
					System.out.println("Friday had a temperature of: " + temperatures.get(4) + " degrees Fahrenheit.");
					break;
				case "saturday":
					System.out.println("Saturday had a temperature of: " + temperatures.get(5) + " degrees Fahrenheit.");
					break;
				case "sunday":
					System.out.println("Sunday had a temperature of: " + temperatures.get(6) + " degrees Fahrenheit.");
					break;
				case "week":
					double sum = 0;
					
					System.out.println("Here's the weather info for the week.");
					for (int i = 0; i < daysOfWeek.size(); i++) {
						System.out.println(daysOfWeek.get(i) + " was " + temperatures.get(i) + " degrees Fahrenheit.");
						sum += temperatures.get(i);
					}
					double average = sum / daysOfWeek.size();
					System.out.printf("The weekly average temperature is: %.1f degrees Fahrenheit\n", average);
					break;
				case "exit":
					System.out.println("Program exited");
					running = false;
					break;
			}
			
			
			
		}
	}

}
