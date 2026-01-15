
/* 
Q22. Print only unique characters while maintaining original order.
 Input : banana
 Output : ban
 */

import java.util.*;
public class StringQ22
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter  String ");
		String s=sc.nextLine();
		
		char []ch=s.toCharArray();
		
		for(int i=0; i<ch.length; i++)
		{   boolean isUnique=true;
	
	
			for(int j=0; j<i; j++)
			{
				if(ch[i]==ch[j])
				{
					isUnique=false;
					break;
				}
			}
			if(isUnique)
			{
				System.out.println(ch[i]);
			}
		}
	}
}

/* 
C:\Program Files\Java\jdk-21\bin\String>java StringQ22.java
Enter  String
banana
b
a
n */