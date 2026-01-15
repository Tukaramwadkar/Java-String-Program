
/* Q2. Write a program to find the length of a string.
 Input : Programming
 Output : 11 */


public class StringQ2
{
	public static void main(String []x)
	{
		String s="Programming";
		int count=0;
		for(int i=0;i<s.length(); i++)
		{
			count++;
		}
		System.out.println("length of String is " +count);
	}
}

/* 
C:\Program Files\Java\jdk-21\bin\String>javac StringQ2.java

C:\Program Files\Java\jdk-21\bin\String>java StringQ2
length of String is 11 */