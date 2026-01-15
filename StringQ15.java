

/* Q15. Write a program to count digits in a string.
 Input : abc123
 Output : 3 */

import java.util.*;
public class StringQ15
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter  String ");
		String s=sc.nextLine();
		
		int count=0;
		
		for(int i=0; i<s.length(); i++)
		{
			char ch=s.charAt(i);
			if(ch>='0'  && ch<='9')
			{
				count++;
			}
		}
		System.out.println("count of digit is " +count);
	}
}

/* 
C:\Program Files\Java\jdk-21\bin\String>java StringQ15.java
Enter  String
abc123
count of digit is 3 */