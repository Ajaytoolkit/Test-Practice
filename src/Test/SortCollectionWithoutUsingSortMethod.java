package Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SortCollectionWithoutUsingSortMethod {

    public static void main(String[] args) {

        List<Integer> l = Arrays.asList(1,5,9,6,8,7);

        int temp=0;
     //   l.reversed();

        for (int i = 0; i < l.size(); i++)
        {
            for (int j = i+1; j < l.size(); j++)
            {
                if (l.get(i)> l.get(j))
                {
                    temp= l.get(i);
                    l.set(i,l.get(j));
                    l.set(j,temp);
                }
            }
        }

        System.out.println(l);

    }
}
