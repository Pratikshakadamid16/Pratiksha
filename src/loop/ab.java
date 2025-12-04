package loop;

public class ab {
ab(int n)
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
		ab obj=new ab(12);

	}

}
