package Test;

public class longDigitStringAddGemini {
    public static void main(String[] args) {

        String num1 = "98765432123456789";
        String num2 = "123456789987654321";

        int i = num1.length()-1;
        int j = num2.length()-1;

        int carry=0;
        StringBuilder sb = new StringBuilder();

        while(i>=0 || j>=0 || carry >0)
        {
            int d1 = (i>=0) ? num1.charAt(i)-'0':0 ;
            int d2 = (j>=0) ? num2.charAt(j)-'0':0;

            int sum = d1+d2+carry;

            carry = sum/10;
            int result = sum%10;
            
            sb.append(result);

            i--;
            j--;
        }
        System.out.println(sb.reverse().toString());
    }
}
