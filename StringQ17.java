
/* Q17. Write a program to find ASCII value of a character from a string.
 Input : A
 Output : 65 */


import java.util.*;
public class StringQ17
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter  String ");
		String s=sc.nextLine();
		
		for(int i=0; i<s.length(); i++)
		{
			int ascii=s.charAt(i);
		
			System.out.println("ascii value of " +s.charAt(i)+ " is " +ascii);
		}
	}
}

/* 
C:\Program Files\Java\jdk-21\bin\String>java StringQ17.java
Enter  String
sfs
ascii value of s is 115
ascii value of f is 102
ascii value of s is 115
 */