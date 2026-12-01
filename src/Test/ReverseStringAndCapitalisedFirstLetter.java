package Test;

public class ReverseStringAndCapitalisedFirstLetter
{
    public static void main(String[] args)
    {
        String str ="Java is a programming language";
        System.out.println("Original String- "+str);

        String rev="";

        for (String s : str.split(" "))
        {
            StringBuilder sb = new StringBuilder();
            sb.append(Character.toUpperCase(s.charAt(0))+s.substring(1));

            rev = sb+" "+rev;
        }
        System.out.println("Reverse String with Capitalised first Letter- "+rev);

    }
}
