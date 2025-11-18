package Part1;

public class breakContinue {

	public static void main(String[] args) {

		int number =0; 
		
		while(number<10)
		{
			number++;
			
			if(number%2 ==0)
			{
				continue;
			}
			
			if(number==9)
			{
				System.out.println("Break condition met at number: "+ number);
				break;
			}
			
			System.out.println("Number:"+ number);
		
		}
		
		
		
		
	}

}
