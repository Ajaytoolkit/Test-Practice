package Test;

public class PrintPrimeNumber {

    public static void main(String[] args)
    {
        int n=2;
        int cnt=0;
        while (cnt<10)
        {
           if (isPrime(n))
           {
               System.out.println(n);
               cnt++;
           }
            n++;
        }
    }

    public static boolean isPrime(int n)
    {
        for (int i=2; i<n; i++)
        {
           if (n%i==0)
           {
               return false;
           }
        }
        return true;
    }

}
