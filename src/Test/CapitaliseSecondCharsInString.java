package Test;

public class CapitaliseSecondCharsInString {

    public static void main(String args[])
    {
        String str = "i my name cc is ajay";

        StringBuilder sb = new StringBuilder();
        StringBuilder sb1 = null;

        String[] sarr = str.split(" ");

        for (String s: sarr)
        {
            if (s.length()>1)
            {
               sb.append(s.substring(0,1)+ Character.toUpperCase(s.charAt(1))+ s.substring(2)).append(" ");
            }
            else
            {
                sb.append(s).append(" ");
            }
        }
        System.out.println(sb.toString().trim());
        System.out.println(sb1.toString().trim());

    }
}
