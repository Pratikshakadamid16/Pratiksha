package loop;
import java.util.*;
public class E {
	protected int x;
	protected int y;
}
public class protected1  extends E
{
	public static void main(String args[])
	{
		E=obj=new E();
		obj x=40;
		System.out.println(obj.x);
		
		obj y=50;
		System.out.println(obj.y);
		protected1 obj1=new protected1();
		obj1=40;
		System.out.println(obj1.x);
		obj1=50;
		Systemout.println(obj1.y);
		}
	

}
