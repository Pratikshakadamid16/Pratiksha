import java.util.Scanner;

public class structure {

	public static void main(String[] args) {
		

	int n,sum=0,i;
	
	System.out.println("Enter any no");
	
	 
    Scanner obj=new Scanner(System.in);
    n=obj.nextInt();
    
    for(i=1;i<n;i++);
    
    {
    	
    	if(i%2==0);
    	
    	{
    		
    		sum=sum+i;
    		
    	}
    }
   if(sum==n)
   {
	   System.out.print("p.n");
	   
   }
   
   else
   {
	   System.out.println("n.p");
   }
   }

}
