package Test;

import java.util.*;

public class ReverseListWithoutUsingReverseMethod {
    public static void main(String[] args) {

        List<String> l = Arrays.asList("a","c","d","e","f","g","h");

        String temp;

        for (int i = 0; i < l.size(); i++)
        {
            for (int j = i+1; j < l.size(); j++)
            {
                temp= l.get(i);
                l.set(i,l.get(j));
                l.set(j,temp);
            }
        }
        System.out.println(l);

        Collections.reverse(l);
   // ----------------- Different Method ----------------------
        int left=0;
        int right = l.size()-1;
        String t;

        while(left<right)
        {
            t= l.get(left);
            l.set(left,l.get(right));
            l.set(right,t);

            left++;
            right--;
        }
        System.out.println(l);

        Collections.reverse(l);
        //------------ different method ----------

        List<String> reverseList = new LinkedList<>();

        for (String s : l)
        {
          reverseList.addFirst(s);
        }
        System.out.print(" Short method "+reverseList);
    }
}
