



/* Q18. Write a program to replace a character in a string.
 Input: banana, 
replace a with o
 Output : bonono */



public class StringQ18
{
	public static void main(String [] x)
	{
		String s="banana";
		char oldchar='a';
		char newchar='o';
		
		String result="";
		
		
		for(int i=0; i<s.length(); i++)
		{
			char ch=s.charAt(i);
			if(ch==oldchar)
			{
				result=result+newchar;
			}
			else
			{
				result=result+ch;
			}
		}
		System.out.println("after replace " +result);
	}
}
				
/* 
C:\Program Files\Java\jdk-21\bin\String>java StringQ18.java
after replace bonono */