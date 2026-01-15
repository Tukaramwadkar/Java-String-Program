
/* 
Q12. Write a program to print the last character of a string.
 Input : India
 Output : a
 */

import java.util.*;
public class StringQ12
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String ");
		String s=sc.nextLine();
		
		char ch=s.charAt(s.length()-1);
		
		System.out.println("last character is " +ch);
	}
}


/* 
C:\Program Files\Java\jdk-21\bin\String>java StringQ12.java
Enter String
India
last character is a */