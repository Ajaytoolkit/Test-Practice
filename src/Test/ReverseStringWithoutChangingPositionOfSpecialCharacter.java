package Test;

public class ReverseStringWithoutChangingPositionOfSpecialCharacter
{
    public static void main(String[] args)
    {
       // String s ="1raj3#";
        String s = "cat&dog#bird";
        char[] carr = s.toCharArray();

        int left=0;
        int right=s.length()-1;

        while(left<right)
        {
            if (!Character.isLetter(carr[left]))
            {
                left++;
            }
            else if (!Character.isLetter(carr[right]))
            {
                right--;
            }
            else
            {
                char c = carr[left];
                carr[left] = carr[right];
                carr[right] = c;
                left++;
                right--;
            }
        }
        System.out.println(carr);
    }
}
