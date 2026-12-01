package Test;

import java.util.ArrayList;

public class RemoveDuplicateElementFromArray {

    public static void main(String[] args) {
        int[] arr = {2, 5, 7, 8, 7, 5};

        for(int i=0; i<arr.length;i++)
        {
            for(int j=i+1;j<arr.length;j++)
            {
                if(arr[i]==arr[j])
                {
                    arr[j]=-1;
                }
            }
        }

        for(int a:arr)
        {
            if(a != -1)
            {
                System.out.print(a+",");
            }
        }

    }
}
