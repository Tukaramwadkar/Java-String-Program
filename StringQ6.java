

/* Q6. Write a program to reverse a given string.
 Input : Java
 Output : avaJ */


public class StringQ6
{
	public static void main(String [] x)
	{
		String s="Java";
		
		
		System.out.println("Reverse String ");
		for(int i=s.length()-1; i>=0; i--)
		{
			char ch=s.charAt(i);
			System.out.print(ch);
		}
	}
}
/* 
C:\Program Files\Java\jdk-21\bin\String>javac StringQ6.java

C:\Program Files\Java\jdk-21\bin\String>java StringQ6
Reverse String
avaJ */