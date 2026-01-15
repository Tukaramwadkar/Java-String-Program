

/* Q4. Write a program to count the number of vowels in a string.
 Input : Education
 Output : 5 */


public class StringQ4
{
	public static void main(String [] x)
	{
		String s="Education";
		int count=0; 
		
		for(int i=0; i<s.length();i++)
		{
			char ch=s.charAt(i);
			
			if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' ||
			    ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U' )
			{
				count++;
			}
		}
		System.out.println("count of vowels presents int string " +count);
		
	}	
}


/* 
C:\Program Files\Java\jdk-21\bin\String>javac StringQ4.java

C:\Program Files\Java\jdk-21\bin\String>java StringQ4
count of vowels presents int string 5 */