package Test;

public class ArraySortInAscendingOrder {

   public static void main (String[] args)
   {
       int[] a = {1,3,9,8,5,7};
       int alen = a.length;
       int t=0;

       for(int i=0; i<alen; i++)
       {
           for(int j=i+1; j<alen; j++)
           {
               if(a[i]> a[j])
               {
                   t= a[i];
                   a[i] = a[j];
                   a[j]=t;
               }
           }
       }
 

       for(int n:a)
       {
           System.out.println(n);
       }

   }
}
