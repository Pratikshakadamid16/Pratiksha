package loop;
import java.util.*;

public class A {
	A()
	{
		int arr[]= {40,30,50,20,80,15};
		
		
		
		
		int i, max;
		max=arr[0];
		for(i=0;i<6;i++)
		{
			if(arr[i]>max)
			{
				max=arr[i];
			}
			
			}
		System.out.println(max);
	}
	public static void main(String[] args) {
		A obj=new A();
		

	}

}
