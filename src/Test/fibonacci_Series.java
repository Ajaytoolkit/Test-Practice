package Test;

public class fibonacci_Series {

    public static void main(String[] args) {
        int fno=0;
        int sno=1;
        System.out.println(fno);
        System.out.println(sno);
        int result= fno+sno;

        while(result< 50)
        {
            System.out.println(result);
          fno = sno;
          sno = result;
          result = fno+sno;
        }

    }
}
  /* Output
         0
         1
         1 0
         2 1
         3 2
         5 3
         8 4
         13 5 */