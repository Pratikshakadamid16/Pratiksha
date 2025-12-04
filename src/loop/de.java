package loop;

public class de {
de(int n)
{
	int sum=0,i;
	for(i=1;i<n;i++)
	{
		if(n%i==0)
			{
			sum=sum+i;
			}
		
			}
	System.out.println(sum);
		}
	


	public static void main(String[] args) {
		de obj=new de(22);

	}

}
