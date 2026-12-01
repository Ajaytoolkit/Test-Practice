package Test;
import java.util.*;
public class OccuranceOfEachCharacter {

    public static void main(String[] args) {

        String s = "automation";

        HashMap<Character,Integer> hm = new HashMap<Character,Integer>();

        for(char c : s.toCharArray())
        {
         if(hm.containsKey(c))
         {
             hm.put(c,hm.get(c)+1);
         }
         else
         {
             hm.put(c,1);
         }

        }

        System.out.println(hm);
    }
}
