

/* Q5. Write a program to count consonants in a string.
 Input: Computer
 Output: 5 */


public class String5
{
	public static void main(String [] x)
	{
		String s="Computer";
		
		int count=0;
		for(int i=0; i<s.length(); i++)
		{
			char ch=s.charAt(i);
			if(ch!='a' && ch!='e' && ch!='i' && ch!='o' && ch!='u' &&
			    ch!='A' && ch!='E' && ch!='I' && ch!='O' && ch!='U' )
			{
				count++;
			}
		}
		System.out.println("consonants count is " +count);
	}
}


/* C:\Program Files\Java\jdk-21\bin\String>javac String5.java

C:\Program Files\Java\jdk-21\bin\String>java String5
consonants count is 5 */