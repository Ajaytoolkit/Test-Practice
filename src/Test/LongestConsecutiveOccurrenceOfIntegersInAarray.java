package Test;

import java.util.Arrays;

public class LongestConsecutiveOccurrenceOfIntegersInAarray {

    public static void main(String[] args) {

        int[] arr = { 4, 3, 25, 6, 7, 8, 9, 2, 3,4,5,6,7, 10 };

        Arrays.copyOfRange(arr,1,4);
        int max=0;
        int count=0;

        for (int i = 0; i < arr.length-1; i++)
        {
            if(arr[i]+1 == arr[i+1])
            {
                count++;
            }
            else
            {
                count=0;
            }
            max = Math.max(max, count);
        }
        System.out.println(max);

    }
}

//
//public static void main(String[] args) {
//    int[] arr = { 4, 3, 25, 6, 7, 8, 9, 2, 3, 10 };
//
//    int[] longest = longestAdjacentConsecutiveSubarray(arr);
//    System.out.println(java.util.Arrays.toString(longest)); // prints the array of the longest run
//}
//
//static int[] longestAdjacentConsecutiveSubarray(int[] arr) {
//    if (arr == null || arr.length == 0) return new int[0];
//
//    int bestStart = 0;
//    int bestLen = 1;
//    int currStart = 0;
//    int currLen = 1;
//
//    for (int i = 0; i < arr.length - 1; i++) {
//        if (arr[i] + 1 == arr[i + 1]) {
//            currLen++;
//        } else {
//            currLen = 1;
//            currStart = i + 1;
//        }
//
//        if (currLen > bestLen) {
//            bestLen = currLen;
//            bestStart = currStart;
//        }
//    }
//    return java.util.Arrays.copyOfRange(arr, bestStart, bestStart + bestLen);
//}