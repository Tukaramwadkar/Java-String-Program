
/* 
Q27. Reverse each word but keep word order same.
 Input : Java is fun
 Output : avaJ si nuf */



import java.util.*;
public class StringQ27
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first String ");
		String s=sc.nextLine();
		
		String words[]=s.split(" ");
		
		for(int i=0; i<words.length; i++)
		{
			String w=words[i];
			String rev="";
			
			for(int j=w.length()-1; j>=0; j--)
			{
				rev=rev+w.charAt(j);
			}
			System.out.println(rev);
		}
	}
}

/* 
C:\Program Files\Java\jdk-21\bin\String>java StringQ27.java
Enter first String
Java is fun
avaJ
si
nuf */