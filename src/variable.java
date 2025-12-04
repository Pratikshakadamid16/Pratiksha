import java.util.*;
public class variable {
	public int p;
	public static int q;
	public int r=30;
	public static int s=20;

	public static void main(String[] args) {
		variable obj1=new variable();
		Scanner obj=new Scanner(System.in);
		System.out.println("Enter the value P");
		obj1.p=obj.nextInt();
		
		System.out.println("Enter the value q");
		q=obj.nextInt();
		
		System.out.println("p="+obj1.p);
		System.out.println("q="+q);

		System.out.println("r="+obj1.r);
		System.out.println("s="+s);
		

	}

}
