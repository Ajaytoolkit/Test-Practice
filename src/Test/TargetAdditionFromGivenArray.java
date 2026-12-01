package Test;

public class TargetAdditionFromGivenArray {


    public static void main(String[] args) {

        int[] arr = {2,7,11,15,2,8,1};
        // target addition should be 9 from any two index postion values and return indices

        for(int i=0; i<arr.length; i++)
        {
            for(int j=i+1; j<arr.length; j++)
            {
                int i1 = arr[i];
                int i2 = arr[j];
                if(arr[i]+arr[j] == 9)
                {
                    System.out.println("indices- "+i+", "+j+" values- "+arr[i]+", "+arr[j]);
                }
            }
        }

    }
}
