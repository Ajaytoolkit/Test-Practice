package Test;

public class MoveAllZerosToEndOfArray {

    public static void main(String[] args) {
        int [] arr ={0,1,0,3,12};
        //o/p 1,3,12,0,0
        int t=0;

       for(int i=0; i<arr.length; i++)
       {
           for(int j=i+1; j<arr.length; j++)
           {
               if(arr[i]<arr[j])
               {
                   t=arr[i];
                   arr[i] = arr[j];
                   arr[j]=t;
                   //break;
               }
           }
       }

  for(int a :arr)
  {
      System.out.print(a +",");
  }

    }
}
