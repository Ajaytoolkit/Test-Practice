package Test;

public class persihard {

    public static void main(String[] args) {

        String  num1 = "98765432123456789";
        String num2 ="123456789987654321";

        int carry=0;
        StringBuffer sb = new StringBuffer();

        int i=num1.length()-1;
        int j=num2.length()-1;

        while(i>=0 || j>=0 || carry>0)
        {
            int d1=0;
            if(i>=0)
            {
                d1 = num1.charAt(i)-'0';
            }
            int d2=0;
            if(j>=0)
            {
                d2 = num2.charAt(j)-'0';
            }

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
