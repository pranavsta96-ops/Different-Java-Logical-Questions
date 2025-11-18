package Part1;

import java.util.Scanner;

public class convertFahrenheitToCelsius {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Input temperature in fahrenheit");
		
		double fahrenheit = sc.nextDouble();
		
		double celsius = ((5*(fahrenheit-32.0))/9.0);
		
		System.out.println(fahrenheit+ " degree fahrenheit is equal to "+ celsius+ " in celsius");
	}

}
