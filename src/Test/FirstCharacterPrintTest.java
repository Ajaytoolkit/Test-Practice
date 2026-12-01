package Test;

import java.util.ArrayList;
import java.util.List;

public class FirstCharacterPrintTest {
    public static void main(String[] args) {

        String str = "i am an auto test";
        char c[] = str.toCharArray();
        int clength = c.length;
        System.out.println("The first character of each word: ");

        for(int i=0; i<c.length; i++)
        {
            if(i==0)
            {
                System.out.println(c[i]);
            }

          else if(c[i]!=' ' && c[i-1] ==' ')
           {
               System.out.println(c[i]);
           }
        }


    }
}

