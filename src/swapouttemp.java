import java.util.*;
public class swapouttemp {
	static void show()
	{
		int i=20;
		int j=10;
		System.out.println("before swapping");
		System.out.println("i="+i);
		System.out.println("j="+j);
		
		i=i+j;
		j=i-j;
		i=i-j;
		
		System.out.println("after swapping");
		System.out.println("i="+i);
		System.out.println("j="+j);
		
	}
	
	public static void main (String args[])
	{
		
		show();	
	}
	
}