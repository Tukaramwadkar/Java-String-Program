

 /* Q41. Write a program to enter the String and sum of the all Digits in a 
 given String.
   input : abcd123pqe12mn12abc
   output is  Sum is  147
   (note  sum of number is 123+12+12 =147) */


public class StringQ41
{
	public static void main(String [] x)
	{
		String s="abcd123pqe12mn12abc";
		
		String word[]=s.split("\\D+");
		int sum=0;
		
		for(int i=0; i<word.length; i++)
		{
			if(!word[i].equals(""))
			{
				sum=sum+Integer.parseInt(word[i]);
			}
		}
		
		System.out.println("Sum is " +sum);
	}
}
/* 

C:\Program Files\Java\jdk-21\bin\String>java StringQ41.java
Sum is 147
 */