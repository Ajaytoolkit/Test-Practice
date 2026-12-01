package Test;

public class ReplaceSpacewith_ {
    public static void main(String[] args) {
        String s = "My name is so and so";
        //"My-name-is-so-and-so"
        StringBuilder sb = new StringBuilder();

        char[] carr = s.toCharArray();

        String newstr="";

        for (int i = 0; i < carr.length; i++)
        {
            if (carr[i] != ' ')
            {
                sb.append(carr[i]);
            }
            else
            {
                sb.append("-");
            }
        }
        System.out.println(sb.toString());
        String[] part = s.split(" ");

        String result = String.join("-", part);

        System.out.println(result);
    }
}
