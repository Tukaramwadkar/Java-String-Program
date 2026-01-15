

/* Q32. Given a string s, return the longest
in s.
 
Example 1:
Input: s = "babad"
Output: "bab"
Explanation: "aba" is also a valid answer.

Example 2:
Input: s = "cbbd"
Output: "bb"

Constraints:
	1 <= s.length <= 1000
	s consist of only digits and English letters. */

import java.util.*;
public class StringQ32
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String");
		String s=sc.nextLine();
		
		String longest="";
		
		for(int i=0; i<s.length(); i++)
		{
			for(int j=i; j<s.length(); j++)
			{
				String sub=s.substring(i, j+1);
				if(isPalindrome(sub) && sub.length()>longest.length())
				{
					longest=sub;
				}
			}
		}
		System.out.println(longest);
	}
		
	public static boolean isPalindrome(String str)
	{
		int start=0;
		int end=str.length()-1;
		
		while(start<end)
		{
			if(str.charAt(start)!=str.charAt(end))
			{
				return false;
			}
			start++;
			end--;
		}
		return true;
	}
}


/* 
C:\Program Files\Java\jdk-21\bin\String>java StringQ32.java
Enter String
babad
bab

C:\Program Files\Java\jdk-21\bin\String>java StringQ32.java
Enter String
cbbd
bb */