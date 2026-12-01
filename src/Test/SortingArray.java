package Test;

public class SortingArray {

    public static void main(String[] args) {

      int [] arr ={0,2,1,2,0,1,1,0};
       // int [] arr ={0,1,0,3,12};
       // int [] arr ={0,5,7,5,0,7,7,0};
       //o/p = 0,0,0,1,1,1,2,2,
        int t= 0;

        for(int i=0; i<arr.length; i++)
        {
            for(int j=i+1;j<arr.length; j++)
            {
                if(arr[i]>arr[j])
                {
                    t=arr[i];       //c = a
                    arr[i]=arr[j];  //a=b
                    arr[j]=t;       // b=c
                }
            }
        }
        for(int n:arr)
        {
            System.out.print(n);
        }

    }
}
