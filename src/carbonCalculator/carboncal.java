package carbonCalculator;
import java.util.Scanner;
public class carboncal {

	public static void main(String[] args) {
// 21 oct 
// CarbonCalculator
		
		System.out.println("================================================================");
		  System.out.println("==== Welcome to our Carbon Calculator ====");
		  System.out.println("==== This calculator will estimate your annual carbon usage ====");
		  System.out.println("================================================================");
		  Scanner scnr = new Scanner(System.in); 
		  
// ask user to calulate
		  System.out.println("Do you want to calculate your carbon footprint?");
		  String permission = scnr.nextLine();
		  if (permission.equalsIgnoreCase("yes"))
				  {
			  // rest code comes here
			  
// Variable for counting footprint stats
			  int footprint = 0;
// Question 1
			  System.out.print("How many cars do you have? ");
			  String cars = scnr.nextLine();
			  
			  
			  
			  
			  
			  
			  
			  
			  
			  
			  
			  
			  
			  
			  
			  
				  }
		  // if user is not interested;
		  else {  
			  System.out.println("Thanks for joining.");
		  } scnr.close();
	}

}
