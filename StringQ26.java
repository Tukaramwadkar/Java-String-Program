
/* 
Q26. Write a java program to check each word separately to see if it reads
 same forward and backward.
 Input : madam level noon java
 Output : madam level noon */


import java.util.*;
public class StringQ26
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first String ");
		String s=sc.nextLine();
		
		String words[]=s.split(" ");
		
		for(int i=0; i<words.length; i++)
		{
			String w=words[i];
			String rev="";
			
			for(int j=w.length()-1; j>=0; j--)
			{
				rev=rev+w.charAt(j);
			}
			if(w.equals(rev))
			{
				System.out.println(w+ " ");
			}
		}
	}
}
				

/* 
C:\Program Files\Java\jdk-21\bin\String>java StringQ26.java
Enter first String
level madam noon java
level
madam
noon */