package Test;

import java.util.List;
import java.util.*;

public class MergeTwoSortedArrayIntoOneSortedArray {

    public static void main(String args[])
    {
        int[] arr1 ={1,2,3};
        int[] arr2 ={4,5,6};

        int n1= arr1.length;
        int n2= arr2.length;

        int i=0;
        int j=0;
        int k=0;

        int[] mergeArr = new int[n1+n2];

        while(i<n1 && j<n2)
        {
            if (arr1[i]<arr2[j])
            {
               mergeArr[k]= arr1[i];
               i++;
            }
            else
            {
                mergeArr[j]= arr2[j];
            }
            k++;
        }

        while (i<n1)
        {
            mergeArr[k] = arr1[i];
            k++;
            i++;
        }

        while(j<n2)
        {
            mergeArr[k] = arr2[j];
            k++;
            j++;
        }

        for (int p : mergeArr)
        {
            System.out.print(p);
        }


        Set<Integer> sortedList = new TreeSet<>();

        for (int b=0; b<arr1.length && b<arr2.length; b++)
        {
            sortedList.add(arr1[b]);
            sortedList.add(arr2[b]);
        }
        System.out.println(sortedList);


    }
}
