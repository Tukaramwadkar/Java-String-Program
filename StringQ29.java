
/* 
Q29. Write a java program to remove a, e, i, o, u from the string.
 Input : education
 Output : dctn
 */

import java.util.*;
public class StringQ29
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String ");
		String s=sc.nextLine();
		String a="";
		
		for(int i=0; i<s.length(); i++)
		{
			char ch=s.charAt(i);
			if(!(ch=='a' || ch=='e' || ch=='i' || 
			         ch=='o' || ch=='u'||
					 ch=='A' || ch=='E' || ch=='I' || 
			         ch=='O' || ch=='U'))
			{
				a=a+ch;
			}
	
		}
		System.out.println(a);
	}
}
/* 
C:\Program Files\Java\jdk-21\bin\String>java StringQ29.java
Enter String
education
dctn */