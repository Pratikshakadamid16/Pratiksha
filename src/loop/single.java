package loop;
import java.util.*;

class B
{
	int x=10,y=20;
}

 class single extends B{
	 

	public static void main(String[] args) {
		single obj=new single();
		System.out.println(obj.x+obj.y);
		
		B obj1=new B();
		System.out.println(obj.x * obj.y);
		

	}

}
