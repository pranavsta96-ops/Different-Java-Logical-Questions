package Part1;

import java.util.Scanner;

public class compareTwoStrings {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your first string");
		
		String str1 = sc.nextLine();
		
		System.out.println("enter your second string");
		
		String str2 = sc.nextLine();
		
		if(str1.equalsIgnoreCase(str2))
		{
			System.out.println("String is equal");
		}
		
		else
		{
			System.out.println("String is not equal");
		}
	}

}
