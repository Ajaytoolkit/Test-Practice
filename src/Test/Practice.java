package Test;

import javax.swing.*;
import java.util.*;


public class Practice
{
    public static void main(String[] args)
    {
        int[][] matrix = {
                {10, 20, 30},
                {40, 50, 60}
        };

     //   int val = matrix[1][2];
       // System.out.println(val);

        for (int i=0; i<matrix.length; i++)
        {
            int k = matrix.length;
            int h = matrix[i].length;

            for (int j=0; j<matrix[i].length; j++)
            {
                int v = matrix[i][j];
                System.out.println(v);
            }
        }

    }
}
