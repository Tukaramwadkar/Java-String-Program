

/* Q21. Traverse the string and count how many times each character appears.
 Input : programming
 Output : p=1 r=2 o=1 g=2 a=1 m=2 i=1 n=1 */



import java.util.*;
public class StringQ21
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter  String ");
		String s=sc.nextLine();
		
		char []ch=s.toCharArray();
		
		for (int i=0;i<ch.length; i++)
		{
			int count=1;
			
			if(ch[i]=='0')
			{
				continue;
			}
			
			for(int j=i+1; j<ch.length;j++)
			{
				if(ch[i]==ch[j])
				{
					count++;
					ch[j]='0';
				}
			}
			System.out.println(ch[i]+ "=" +count+ " ");
		}
	}
}


/* 
C:\Program Files\Java\jdk-21\bin\String>java StringQ21.java
Enter  String
programming
p=1
r=2
o=1
g=2
a=1
m=2
i=1
n=1 */
