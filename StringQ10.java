
/* 
Q10. Write a program to count total words in a string.
 Input : Java is easy
 Output : 3 */

import java.util.*;
public class StringQ10
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String ");
		String s=sc.nextLine();
		int count=0;
		
		String words[]=s.split(" ");
		for(int i=0; i<words.length; i++)
		{
			count++;
			System.out.println(words[i]);
			
		}
		System.out.println("word count is " +count);
	}
}
/* 
C:\Program Files\Java\jdk-21\bin\String>javac StringQ10.java

C:\Program Files\Java\jdk-21\bin\String>java StringQ10
Enter String
Java is easy
Java
is
easy
word count is 3 */