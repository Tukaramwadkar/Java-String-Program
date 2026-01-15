
/* 
Q31. Given a string s, find the length of the longest without duplicate
 characters.
Example 1:
Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3. Note that "bca" and 
"cab" are also correct answers.

Example 2:
Input: s = "bbbbb"
Output: 1
Explanation: The answer is "b", with the length of 1.

Example 3:
Input: s = "pwwkew"
Output: 3
Explanation: The answer is "wke", with the length of 3.
 */

import java.util.*;
public class StringQ31
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String ");
		String s=sc.nextLine();
		
		int max=0;
		
		for(int i=0; i<s.length(); i++)
		{
			String temp="";
			for(int j=i; j<s.length(); j++)
			{
				if(temp.indexOf(s.charAt(j))!=-1)
				break;
			
				temp=temp+s.charAt(j);
				if(temp.length()>max)
				{
					max=temp.length();
				}
			}
		}
		System.out.println("max length String is:- " +max);
	}
}

/* 
C:\Program Files\Java\jdk-21\bin\String>java StringQ31.java
max length String is:- 3 

C:\Program Files\Java\jdk-21\bin\String>java StringQ31.java
Enter String
bbbbbbb
max length String is:- 1

C:\Program Files\Java\jdk-21\bin\String>java StringQ31.java
Enter String
pwwwkew
max length String is:- 3
*/