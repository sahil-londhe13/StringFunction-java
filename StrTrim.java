public class StrTrim
{
    public static String trim(String s)
    {
        String s1=s.trim();
        return s1;
    }
    public static void main (String args[])
    {
        String s ="  Bright Path Institute    ";
        System.out.println(trim(s));
    }
}