package loop;

public class I {
void show(float x)
{
	System.out.println("SUN");
}
void show(double m)
{
	System.out.println("MOON");
}
	public static void main(String[] args) {
		I obj=new I ();
		obj.show(4);
		obj.show(1.4);
	}

}
