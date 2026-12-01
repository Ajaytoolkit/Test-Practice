package Test;

public class ArraySortwithAdjacentNumber {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5,6};

        //O/p = 214365
        for(int i =0; i<a.length; i+=2)
        {
            for(int j=i+1; j<a.length; j++)
            {
                int temp =0;
                if(a[i]<a[j])
                {
                    temp= a[i];
                    a[i]=a[j];
                    a[j]= temp;
                }
                break;
            }
        }

        for (int k: a)
        {
            System.out.print(k);
        }
    }
}
