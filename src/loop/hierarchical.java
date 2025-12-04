package loop;
import java.util.*;

class C
{

	int x=10,y=20;
}


 class hierarchical extends C
 {

	public static void main(String[] args) {
		hierarchical obj=new hierarchical();
		System.out.println(obj.x+obj.y);
		
		C obj1=new C();
		System.out.println(obj.x - obj.y);
		

	}

}
