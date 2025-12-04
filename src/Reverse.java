import java.util.*;
public class Reverse {

	public static void main(String[] args) {
		
		int n,rem,sum=0,i;
		
		System.out.println("Enter any no");
		
		 
	    Scanner obj=new Scanner(System.in);
	    n=obj.nextInt();
	    
	    for(i=n;i>0;i=i/10);
	    {
	   rem =i%10;
	    sum=sum*10+rem;
	    
		}
		
		System.out.println(sum);
		
	    	
		

	}

}
