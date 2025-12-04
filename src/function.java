import java.util.*;
public class function {
	void show()
	{
		int a,b,c,si;
		a=1000;b=2;c=2;
		si=(a*b*c)/100;
		System.out.print(si);
		
	}
	static void avg()
	{
		int p=10,q=20,r=30,s=40,t=50,avg;
		avg=(p+q+r+s)/5;
		System.out.print(avg);
	}
	public static void main(String args[])
	{
		function obj=new function();
		obj.show();
		avg();
		
	}

}
