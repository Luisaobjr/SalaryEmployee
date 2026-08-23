package Program;

import java.util.Locale;
import java.util.Scanner;

import Entities.Employee;

public class Program {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		Employee func = new Employee();
		
		System.out.println("Name");
		func.name = sc.next();
		System.out.println("Gross Salary");
		func.grossSalary = sc.nextDouble();
		System.out.println("Tax");
		func.tax = sc.nextDouble();
		
		
		System.out.println(func.toString());
		
		System.out.println("which percentage to increase salary? ");
		func.increaseSalary(sc.nextDouble());
		
		System.out.println(func.toString());
		
		
		sc.close();
		
	}

}
