

/* Q14. Write a program to check whether a string is empty or not.
 Input : " "
 Output : String is empty */


import java.util.*;
public class StringQ14
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter  String ");
		String s=sc.nextLine();
		
		if(s.trim().length()==0)
		{
			System.out.println("String is empty");
		}
		else
		{
			System.out.println("String not empty");
		}
	
	}
}

/* 
C:\Program Files\Java\jdk-21\bin\String>java StringQ14.java
Enter  String

String is empty

C:\Program Files\Java\jdk-21\bin\String>java StringQ14.java
Enter  String
dfd
String not empty */