
/* 
Q19. Write a program to count occurrence of a given character in a string.
  Input: programming, 
 	Character→ g
  Output: 2 */


import java.util.*;
public class StringQ19
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter  String ");
		String s=sc.nextLine();
		
		System.out.println("Enter character to compare");
		char ch=sc.next().charAt(0);
		int count=0;
		
		for(int i=0; i<s.length(); i++)
		{
			if(s.charAt(i)==ch)
			{
				count++;
			}
		}
		System.out.println("the occurrence of " +ch+ " is " +count);
	}
}

/* 
C:\Program Files\Java\jdk-21\bin\String>java StringQ19.java
Enter  String
programming
Enter character to compare
g
the occurrence of g is 2

C:\Program Files\Java\jdk-21\bin\String>java StringQ19.java
Enter  String
engineering
Enter character to compare
e
the occurrence of e is 3 */