

/* Q16. Write a program to remove all spaces from a string.
 Input : Java Programming
 Output : JavaProgramming */


import java.util.*;
public class StringQ16
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter  String ");
		String s=sc.nextLine();
		
		String result="";
		
		for(int i=0; i<s.length(); i++)
		{
			char ch=s.charAt(i);
			
			if(ch !=' ')
			{
				result=result+ch;
			}
		}
		System.out.println(result);
	}
}
/* 

C:\Program Files\Java\jdk-21\bin\String>java StringQ16.java
Enter  String
Java Programming
JavaProgramming */