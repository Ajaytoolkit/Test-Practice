package Test;

public class fizzbuzz {

    public static void main(String[] args) {

        int n= 15;
        int i=1;

        while(i<=n)
        {
            if(i%3 == 0 && i%5 == 0)
            {
                System.out.println("FizzBuzz -" +i);
                i++;
            }
            else if(i%5 == 0 )
            {
                System.out.println("Buzz -" +i);
                i++;
            }
            else if (i%3 == 0 )
            {
                System.out.println("Fizz -" +i);
                i++;
            }
            else
            {
                System.out.println(i);
                i++;
            }

        }

    }

}
