

/* Q25. Two strings are anagrams if they contain same characters with same frequency.
 Input : listen, silent
 Output : Anagram */


import java.util.*;
public class StringQ25
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first String ");
		String s=sc.nextLine();
		
		System.out.println("Enter second String ");
		String s1=sc.nextLine();
		
		boolean flag=false;
		for(int i=0; i<s.length(); i++)
		{
			for(int j=0; j<s1.length(); j++)
			{
				char ch = s.charAt(i);
				char ch1 = s1.charAt(j);
				if(ch == ch1 && s.length()==s1.length())
				{
					flag=true;
					break;
				}
				
			}
		}
		if(flag)
		{
			System.out.println("Strings is anagrams");
		}
		else
		{
			System.out.println("Strings are not anagrams");
		}
	}
}

/* 
C:\Program Files\Java\jdk-21\bin\String>java StringQ25.java
Enter first String
kunal
Enter second String
lanuk
Strings is anagrams

C:\Program Files\Java\jdk-21\bin\String>java StringQ25.java
Enter first String
kunal
Enter second String
yash
Strings are not anagrams */