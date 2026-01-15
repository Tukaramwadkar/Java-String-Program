

/* Q13. Write a program to compare two strings.
 Input: String1- Java, String2- Java
 Output : Strings are equal */



import java.util.*;
public class StringQ13
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first String ");
		String s=sc.nextLine();
		
		System.out.println("Enter second String ");
		String s1=sc.nextLine();
		
		s=s.concat(s1);
		System.out.println("After concat " +s);
	}
}

/* 
C:\Program Files\Java\jdk-21\bin\String>java StringQ13.java
Enter first String
Hello
Enter second String
World
After concat HelloWorld */