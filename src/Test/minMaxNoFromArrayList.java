package Test;

import java.util.ArrayList;
import java.util.Collections;

public class minMaxNoFromArrayList {

    public static void main(String[] args) {
     //   int max=0, min=0;

        ArrayList<Integer> al = new ArrayList<>();
        al.add(3);
        al.add(1);
        al.add(2);
        al.add(4);

        int min = al.get(0);
        int max = al.get(0);

        for (int j: al) {
            if (j<min ) {
                min = j;
            }
        }

        for(int i: al) {
            if (i>max) {
                max = i;
            }
        }



        System.out.println("max = " + max+" min = "+min);
    }
    }

