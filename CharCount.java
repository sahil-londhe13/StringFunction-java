import java.util.Scanner;
public class CharCount{
    public static int charcount(String s)
    {
        int count=1;
        boolean flag=false;
        for (int i=0;i<s.length()-1;i++)
        {
            if(s.charAt(i)>= 'A' && s.charAt(i)<='Z' || s.charAt(i)>= 'a' && s.charAt(i)<='z')
            {
                count=count+1;
                flag=true;
            }
        }
        if(flag!=true)
         {
            return 0;
        }
        return count;
    }
    public static void main (String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String:");
        String s1=sc.nextLine();
        String s=s1.trim();
        System.out.println("Characters in string are:"+charcount(s));
    }
}