package Part1;

public class breakStatement {

	public static void main(String[] args) {

		int number =1; 
		
		while(true)
		{
			System.out.println("Number:"+ number);
			
			if(number==5)
			{
				System.out.println("Break loop, Condition meet");
				break;
			}
			number++;
		}
	}

}
