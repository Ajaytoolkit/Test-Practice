package Test;

import java.util.ArrayList;

public class RemoveDuplicatewithoutHashmap {

    public static void main(String[] args) {

        String s= "ajay";
        char[] charr= s.toCharArray();
        StringBuilder sb = new StringBuilder();

       for(char c : charr)
       {
           if(sb.indexOf(String.valueOf(c)) == -1)
           {
               sb.append(c);
           }
       }
        System.out.println(sb);
    }
}
