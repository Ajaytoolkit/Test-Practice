package Test;

public class CheckStringaaabbAndababa {

static boolean checkStr(String s)
{
    boolean seen=false;
    
    for (char c: s.toCharArray())
    {
        if (c =='b')
        {
            seen=true;
        } else if ( c =='a' && seen)
        {
            return false;
        }
    }
    return true;
}

public static void main(String[] args)
{
    System.out.println(checkStr("aaabb"));
    System.out.println(checkStr("ababa"));
}


}
