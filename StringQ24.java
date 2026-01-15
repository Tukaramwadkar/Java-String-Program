
/* 
Q24. Write a java program to convert first character of each word to uppercase.
 Input : java is easy
 Output : Java Is Easy
  */
 
import java.util.*;
public class StringQ24
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter  String ");
		String s=sc.nextLine();
	
		String words[]=s.split(" ");
		String result=" ";
		for(int i=0; i<words.length; i++)
		{
			String word=words[i];
			
			String capWord=word.substring(0,1).toUpperCase()+word.substring(1);
			
			result=result+capWord+" ";
		
		}
		System.out.println(result.trim());
		
	}
}
		
/* 
C:\Program Files\Java\jdk-21\bin\String>java StringQ24.java
Enter  String
java is easy
Java Is Easy */