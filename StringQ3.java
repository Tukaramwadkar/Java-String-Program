

 /* 
Q3. Write a program to count total characters in a string (excluding spaces).
 Input : Java Language
 Output : 12
 */

public class StringQ3
{
	public static void main(String [] x)
	{
		String s="Java Language";
		
		int count=0;
		for(int i=0; i<s.length(); i++)
		{
			if(s.charAt(i)!=' ')
			{
				count++;
			}
		}
		System.out.println("count of characters are " +count);
	}
}
			
/* 
C:\Program Files\Java\jdk-21\bin\String>javac StringQ3.java

C:\Program Files\Java\jdk-21\bin\String>java StringQ3
count of characters are 12 */