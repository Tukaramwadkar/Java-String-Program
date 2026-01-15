
/* Q20. Write a program to check whether a string contains a substring.
 Input: Java Programming, 
Java
 Output : Substring found */


import java.util.*;
public class StringQ20
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter  String ");
		String s=sc.nextLine();
		
		System.out.println("Enter substring  to check");
		String s1=sc.nextLine();
		
		boolean found=false;
		for(int i=0; i<s.length()-s1.length(); i++)
		{
			int j;
			for(j=0; j<s1.length(); j++)
			{
			
				if(s.charAt(i+j)!=s1.charAt(j))
				{
					break;
				}
			}
			if(j==s1.length())
			{
				found=true;
				break;
			}
		}
		if(found)
		{
			System.out.println("Substring  found");
		}
		else
		{
			System.out.println("not found");
		}
	}
}


/* 
C:\Program Files\Java\jdk-21\bin\String>java StringQ20.java
Enter  String
java programming
Enter substring  to check
hello
not found */