package Test;

import java.util.*;

public class removeDuplicateFromTwoLists {

    public static void main(String args[]) {
        List<String> s1 = new ArrayList<>();
        List<String> s2 = new ArrayList<>();
        List<String> temp = new ArrayList<>();
        s1.add("Ajay");
        s1.add("Hajare");
        s1.add("Shyam");
        s1.add("Hajare");
        s1.add("Sam");
        System.out.println("s1 - " + s1);
        s2.add("Ram");
        s2.add("Shyam");
        s2.add("Ram");
        s2.add("Shyam");
        s2.add("Ajay");
        System.out.println("s2 - " + s2);
        
        Collections.sort(s1);
        System.out.println(s1);
        HashSet<String> h1 = new HashSet<>();

        for(String s : s1)
        {
            h1.add(s);
        }

        h1.addAll(s1);
        h1.addAll(s2);

        //System.out.println(h1);


    }

}
