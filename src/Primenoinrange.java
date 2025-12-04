import java.util.*;
public class Primenoinrange {

	public static void main(String[] args) {
		
		int n,i,count=0;
		System.out.println("Enter number");
		Scanner obj=new Scanner(System.in);
		n=obj.nextInt();
		
		for(n=1;n<=100;n++)
			
		{
			
			if (n%i==0)
			{
				count ++;
				
			}
		}
		
		if(count==0)
			
		{
			System.out.println(n);
		}
	}

}
