package Test;

public class ReverseStringWithoutChangingPostionOfSpecialCharacters {


    public static void main(String[] args)
    {
         String s ="1raj3#";
       // String s = "cat&dog#bird ";
                //"a,b&c#e";

        char[] sarr = s.toCharArray();

        char[] temp =  new char[s.length()];
        StringBuilder sb = new StringBuilder();

        int t=0;
        String rev="";

        for (char c: sarr)
        {
            if (Character.isLetter(c))
           // if ((c >='a' && c<='z')||(c>='A' && c<='Z'))
            {
               rev = c+rev;
            }
            else
            {
                sb.append(rev);
                sb.append(c);
                rev="";
            }
        }
        System.out.println(sb.toString().trim());


//        String s = "cat&dog#bird";
//
//        char[] carr = s.toCharArray();
//
//        char[] temp = new char[carr.length];
//
//        String rev="";
//
//        int t=0;
//
//        for(int i=0; i< carr.length; i++)
//        {
//            char c = carr[i];
//            if ((c>='a'&& c<='z') || (c>='A' && c<='Z'))
//            {
//                temp[t] = c;
//                t++;
//            }
//        }
//
//        int p = t-1;
//        for (int j=0; j<carr.length; j++)
//        {
//            if ((carr[j]>='a'&&carr[j]<='z')||(carr[j]>='A'&& carr[j]<='Z'))
//            {
//                carr[j]=temp[p];
//                p--;
//            }
//        }
//
//        System.out.println(carr);
    }
}
