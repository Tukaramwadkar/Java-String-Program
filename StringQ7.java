

/* Q7. Write a program to check whether a string is palindrome or not.
 Input : madam
 Output : Palindrome */



import java.util.*;
public class StringQ7
{
	public static void main (String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any String ");
		String s=sc.nextLine();
		String originalStr=s;
		
		String rev="";
		
		for(int i=s.length()-1; i>=0; i--)
		{
			rev=rev+s.charAt(i);
		}
			
		if(originalStr.equals(rev))
		{
			System.out.println("String is palindrome");
		}
		else
		{
		System.out.println("Not palindrome");
		}
		
	}
}

	/* 		
	C:\Program Files\Java\jdk-21\bin\String>javac StringQ7.java

C:\Program Files\Java\jdk-21\bin\String>java StringQ7
Enter any String
madam
String is palindrome
			 */