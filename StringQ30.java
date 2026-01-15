
/* 
Q30. Write a java program to arrange characters in ascending order.
 Input : dcba
 Output : abcd */


import java.util.*;
public class StringQ30
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String ");
		String s=sc.nextLine();
		
		char ch[]=s.toCharArray();
		
		Arrays.sort(ch);
		for(int i=0; i<ch.length; i++)
		{
			System.out.print(ch[i]);
		}
	}
}
/* 
C:\Program Files\Java\jdk-21\bin\String>java StringQ30.java
Enter String
dcba
abcd */