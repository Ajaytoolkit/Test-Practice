package Test;

public class RotateArrayFromThirdIndex {

    public static void main(String[] args) {
        int[] arr = {30,5,10,3,17,40,70};
        int index = 3;
        int n = arr.length;
        int[] temp =new int[index];

        for(int i = 0; i<index; i++)
        {
            temp[i]=arr[i];
        }
        for(int i=index; i<n;i++)
        {
            arr[i-index]= arr[i];

        }
        for(int i=0;i<index;i++)
        {
         arr[n-index+i]=temp[i];
        }

        for(int a:arr)
        {
            System.out.print(a);
        }
        }
}
