package Test;

public class SecondandThirdLargestNumberFromArray {
    public static void main(String[] args) {

        int[] arr = {15, 12, 10, 16};
        int largest = 0, secondlarg = 0, thirdlarg = 0;
        for (int i : arr) {
            if (i > largest)
            {
                thirdlarg = secondlarg;
                secondlarg = largest;
                largest = i;
            }
            else if (i > secondlarg)
            {
                secondlarg = i;
            }
            else if (i > thirdlarg)
            {
                thirdlarg = i;
            }


        }
        System.out.println("Largest -" + largest);
        System.out.println("Second Larg - " + secondlarg);
        System.out.println("Third Larg - " + thirdlarg);

    }
}
