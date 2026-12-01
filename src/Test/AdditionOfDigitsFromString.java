package Test;

class AdditionOfContinousDigits
{
    public void additionOfDigits(String str)
    {
        int sum=0;
        int temp=0;
        String regrex = "[^0-9]";
        String num = str.replaceAll(regrex,"");

        for(char c : num.toCharArray())
        {
            sum += Integer.parseInt(String.valueOf(c));
        }

        System.out.println("sum- "+sum);
    }
}
class SumOfDigits
{
    public void additionOfDigits(String str)
    {
        int sum=0;
        String temp="0";

        for (int i = 0; i < str.length() ; i++) {
            char c = str.charAt(i);

            if(Character.isDigit(c))
            {
            temp += c;
            }
            else {
                sum += Integer.parseInt(temp);
                temp = "0";
            }
        }
        System.out.println("Sum- "+sum);
    }

}





public class AdditionOfDigitsFromString {

    public static void main(String[] args) {
        String str = "12abc20yz68 ";
        AdditionOfContinousDigits acd = new AdditionOfContinousDigits();
        acd.additionOfDigits(str);
        SumOfDigits sod = new SumOfDigits();
        sod.additionOfDigits(str);
    }
}
