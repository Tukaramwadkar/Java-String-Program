
/* Q8. Write a program to convert a string into uppercase.
 Input : java
 Output : JAVA */


import java.util.*;
public class StringQ8
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String");
		String s=sc.nextLine();
		
		String s1=s.toUpperCase();
		System.out.println("after converting " +s1);
	}
}
		
/* 
C:\Program Files\Java\jdk-21\bin\String>java StringQ8.java
Enter String
wdefe
after converting WDEFE */