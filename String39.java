/* 
Q39. Write a Java program to Enter the String and  Reverse it
  input : I am indian
  output : naidni ma I */

import java.util.*;
public class String39
{
	public static void main(String []x )
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String ");
		String s=sc.nextLine();
		
		char ch[]=s.toCharArray();
		
		for(int i=ch.length-1;i>=0; i--)
		{
			System.out.print(ch[i]);
		}
	}
}
/* 
C:\Program Files\Java\jdk-21\bin\String>java String39.java
Enter a String
I am indian
naidni ma I */