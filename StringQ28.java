/* 
Q28. Write a java program to Check character whose frequency is 1 
and appears first.
 Input : swiss
 Output : w
 */
import java.util.*;
public class StringQ28
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String ");
		String s=sc.nextLine();
		
		for(int i=0; i<s.length(); i++)
		{
			int count=0;
			for(int j=0; j<s.length(); j++)
			{
				if(s.charAt(i)==s.charAt(j))
				{
					count++;
				}
			}
			if(count==1)
			{
				System.out.println(s.charAt(i));
				break;
			}
		}
	}	
	
}

/* 
C:\Program Files\Java\jdk-21\bin\String>java StringQ28.java
Enter String
swiss
w */