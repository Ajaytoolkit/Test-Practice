package Test;

import java.util.Arrays;

public class VerifyAnagramsOfTwoStrings {

    public static void main(String[] args) {
        String s1 = "geeks";
        String s2 = "kseeg";

        char[] s1arr = s1.toCharArray();
        char[] s2arr = s2.toCharArray();

        if(s1.length()==s2.length())
        {
            Arrays.sort(s1arr);
            Arrays.sort(s2arr);

            Arrays.equals(s1arr,s2arr);

            System.out.println("Strings are anagrams:- "+s1+" "+s2);
        }


    }
}
