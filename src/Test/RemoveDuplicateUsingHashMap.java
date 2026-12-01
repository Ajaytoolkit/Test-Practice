package Test;

import java.util.HashSet;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class RemoveDuplicateUsingHashMap {
    public static void main(String args[]) {

        String s= "ajay";
        HashSet<Character> hs = new HashSet<Character>();
        char[] charr = s.toCharArray();

        for(char c : charr)
        {
            hs.add(c);
        }

        System.out.println(hs);


        HashSet<Integer> hs1 = new HashSet<Integer>();

         int[] num = {1,2,3,2,1};


        for(int n : num)
        {
           hs1.add(n);
        }

        System.out.println(hs1);

    }
}