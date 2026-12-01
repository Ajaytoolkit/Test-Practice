package Test;

public class ArmstrongNumber {

    public static void main(String[] args) {
        int number = 153;

        int totalCount=0;
        int temp=number;

        while(temp>0)
        {
            temp = temp/10;
           // int i = number%10;
            totalCount++;
        }

        temp = number;
        int sum=0;

        while(temp>0)
        {
            int reminder = temp%10;
            sum += Math.pow(reminder, totalCount);
            temp = temp/10;
        }

        System.out.println(sum);


        int a= 153;
        int tem = a;
        int result=0;

        while (a>0)
        {
            int last = a%10;
            result= result+ (last*last*last);
            a=a/10;
        }
        if (tem == result)
        {
            System.out.println(tem);
        }
        else
        {
            System.out.println(tem);
        }
    }
}
