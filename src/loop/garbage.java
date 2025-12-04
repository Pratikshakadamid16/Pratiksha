package loop;
import java.util.*;
public class gar1
{
	public void finalize()
	{
		System.out.println("garbage collector");
	}

	public static void main(String[] args) {
		garbage s1=new garbage1();
        garbage s2=new gar1();
        s1=null;
        s2=null;
        System.gc();
	}

}
