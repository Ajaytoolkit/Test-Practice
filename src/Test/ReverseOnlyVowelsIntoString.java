package Test;

public class ReverseOnlyVowelsIntoString {
//Time Complexity: O(n)
//Space Complexity: O(n)

    public static void main(String[] args)
    {
        String s = "rajeev";
        char[] sarr = s.toCharArray();

        int left = 0;
        int right = sarr.length-1;

        while (left < right)
        {
            char l = sarr[left];
            char r = sarr[right];
            if ((l=='a'||l=='e'||l=='i'||l=='o'||l=='u') && (r=='a'||r=='e'||r=='i'||r=='o'||r=='u'))
            {
                sarr[left]=r;
                sarr[right]=l;
            }
            left++;
            right--;
        }

        String result = String.valueOf(sarr);
        System.out.println(result);
    }
}
