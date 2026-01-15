

/* Q23. Split the string into words and find the word with maximum length.
 Input : Java is very powerful
 Output : powerful */


import java.util.*;
public class StringQ23
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter  String ");
		String s=sc.nextLine();
		
		String [] words=s.split(" ");
		
		String maxWord=words[0];
		
		for(int i=1; i<words.length; i++)
		{
			if(words[i].length()> maxWord.length())
			{
				maxWord=words[i];
			}
		}
		
		System.out.println("max length word is:- " +maxWord);
	}
}


/* 
C:\Program Files\Java\jdk-21\bin\String>java StringQ23.java
Enter  String
java is very powerful
max length word is:- powerful */
