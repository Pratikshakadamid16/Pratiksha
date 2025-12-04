package loop;
import java.util.*;

public class multiplication {

	public static void main(String[] args) {
		int a[][]=new int[2][2];
		int b[][]=new int[2][2];
		int c[][]=new int [2][2];
		int i,j,n;
		System.out.println("Enter the size");
		Scanner obj=new Scanner(System.in);
		n=obj.nextInt();

		System.out.println("Enter element");
		for(i=0;i<n;i++)
		{
		for(j=0;j<n;j++)
		{
		a[i][j]=obj.nextInt();
		}
		}

		System.out.println("Enter element");
		for(i=0;i<n;i++)
		{
		for (j=0;j<n;j++)
		{
		b[i][j]=obj.nextInt();
		}
		}

		System.out.println("Multipication is");
		for(i=0;i<n;i++)
		{
		for(j=0;j<n;j++)
		{
		c[i][j]=a[i][j]*b[i][j];
		System.out.println("\t"+c[i][j]);
		}
		System.out.println();
		}
		}
		


			



		
		
		

	}


