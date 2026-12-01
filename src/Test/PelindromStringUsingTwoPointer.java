package Test;

public class PelindromStringUsingTwoPointer {

    public static boolean isPelindrom(String s)
    {
        int start=0;
        int end = s.length()-1;

        while(start<end)
        {
            if (s.charAt(start) != s.charAt(end))
            {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
    public static void main(String[] args) {

        String s = "racecar";
        String s2 = "ajay";

        System.out.println(s+" is Pelindrom "+isPelindrom(s));
        System.out.println(s+" is Pelindrom "+isPelindrom(s2));

    }
}
