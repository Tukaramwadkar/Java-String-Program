

/* Q40. Write a java program to Enter the String and  count occurrences 
of a all character in given string.
 input : abcdabcdefab
  a--->3
  b--->3
  c--->2
  d--->2
  e--->1
  f--->1 */


import java.util.*;
public class StringQ40
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String ");
		String s=sc.nextLine();
		
		char ch[]=s.toCharArray();
		
		for(int i=0; i<ch.length; i++)
		{
			int count=1;
			if(ch[i]=='0')
			{
				continue;
			}
			
			for(int j=i+1; j<ch.length; j++)
			{
				if(ch[i]==ch[j])
				{
					count++;
					ch[j]='0';
				}
			}
			System.out.println(ch[i]+ "----->" +count);
		}
	}
}


/* 
C:\Program Files\Java\jdk-21\bin\String>java StringQ40.java
Enter String
abcdabcdefab
a----->3
b----->3
c----->2
d----->2
e----->1
f----->1 */