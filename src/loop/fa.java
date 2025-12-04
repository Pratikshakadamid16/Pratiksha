package loop;

public class fa {
fa(int n)
{
	int i=n,fact=1;
	for(i=n;i>=1;i--)
	{
	fact*=i;
		fact=fact*i;
	}
		
		System.out.println(fact);
			
		}
	
	public static void main(String[] args)
	{
		fa obj=new fa(5);
	}

	}


