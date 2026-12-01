package Test;

public class FindLongestSubstringAndLengthUsingStringBuffer {

   public static void main(String[] args) {
       String input = "abcabcbb";
       int maxLen = 0;
       String longest = "";

       for(int i=0; i<input.length(); i++)
       {
           StringBuffer sb = new StringBuffer();
           for(int j=i; j<input.length(); j++)
           {
               char c = input.charAt(j);

               int ind = sb.indexOf(String.valueOf(c));

               if(sb.indexOf(String.valueOf(c)) != -1)
               {
                   break;
               }
               sb.append(c);
           }

           if(sb.length()>maxLen)
           {
               maxLen = sb.length();
               longest = sb.toString();
           }
       }
       System.out.println("maxLen- "+ maxLen +" longest- "+longest);

   }
}

