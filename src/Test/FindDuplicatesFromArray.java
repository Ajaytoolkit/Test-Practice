package Test;

import java.util.HashSet;
import java.util.Set;

public class FindDuplicatesFromArray {
    public static boolean hasDuplicate(int[] nums)
    {
        Set<Integer> hs = new HashSet<>();

        for(int i : nums)
        {
           if (!hs.add(i))
            {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args)
    {
        int[] a = {1,2,3,4,1};

        System.out.println("Has duplicates "+hasDuplicate(a));

    }

}
