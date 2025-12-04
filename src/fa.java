import java.util.*;
public class fa {
	void display()
	{
		double t,T;
		System.out.print("Enter temp in farenhite");
		Scanner obj1=new Scanner(System.in);
		t=obj1.nextDouble();
		T=(t-32)*5/9;
		System.out.print(T);
	}
	public static void main(String args[])
	{
		fa obj=new fa();
		obj.display();
	}

}
