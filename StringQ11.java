
/* 
Q11. Write a program to print the first character of a string.
 Input : Apple
 Output : A */


import java.util.*;
public class StringQ11
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String ");
		String s=sc.nextLine();
		
		char ch=s.charAt(0);
			
		System.out.println("first character is " +ch);
	}
}


/* 
C:\Program Files\Java\jdk-21\bin\String>java StringQ11.java
Enter String
Apple
first character is A */