package Test;

public class FindLongestSubstringAndLength {

   public static void main(String[] args) {
       String input = "abcabcb";
       int maxLen = 0;
       String longest = "";


   for(int i=0; i<input.length(); i++)
   {
       String subStr="";

       for(int j=i; j<input.length(); j++)
       {
          char c = input.charAt(j);
          if(subStr.indexOf(c) != -1)
          {
              break;
          }
          subStr += c;
       }

       if(subStr.length()>maxLen)
       {
           maxLen = subStr.length();
           longest = subStr.toString();
       }
   }
       System.out.println("maxLen- "+maxLen+" longest- "+longest);
   }
}

