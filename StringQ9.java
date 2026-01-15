
/* Q9. Write a program to convert a string into lowercase.
 Input : HELLO
 Output : hello */

import java.util.*;
public class StringQ9
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String ");
		String s=sc.nextLine();
		
		String s1=s.toLowerCase();
		
		System.out.println("In lowercase case "+s1);
	}
}
/* 
C:\Program Files\Java\jdk-21\bin\String>javac StringQ9.java

C:\Program Files\Java\jdk-21\bin\String>java StringQ9
Enter String
DQDQ
In lowercase case dqdq */