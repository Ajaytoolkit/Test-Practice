package Test;

import java.util.Arrays;
import java.util.*;

public class SortingEvenOddnumberOfArray {
    public static void main(String[] args) {
        int[] number = {1, 2, 3, 4, 5, 6, 7};
       // int numberarrlength = number.length;
        int[] temp = new int[7];
        int p = 0;
        List<Integer> even = new ArrayList<>();

        List<Integer> odd = new ArrayList<>();

        for (int n : number) {
            if (n % 2 == 0) {
                even.add(n);
            } else if (n % 2 != 0) {
                odd.add(n);
            }
        }

        for (int i = 0; i < even.size(); i++) {
            temp[i] = even.get(i);
            p++;
        }

        for(int i=0; i<odd.size(); i++)
        {
            temp[p]=odd.get(i);
            p++;
        }

        for(int n : temp)
        {
            System.out.print(n);
        }
    }
}
