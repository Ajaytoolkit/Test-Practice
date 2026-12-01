package Test;

public class FindMissingEleFromArray {

    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5, 6};

        int n = arr.length + 1;
        int expectedsum = n * (n + 1) / 2;

        int actualsum=0;

        for (int i : arr) {
            actualsum += i;
        }
        int missingEle = expectedsum-actualsum;

        System.out.println("Missing Ele from array "+missingEle);
    }
}
