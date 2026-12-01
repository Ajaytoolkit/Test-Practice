package Comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class StudMain {

    public static void main(String[] args)
    {
        List<Students> stud = new ArrayList<>();
        stud.add(new Students(001, "ajay", 99.00));
        stud.add(new Students(002, "ram", 90.00));
        stud.add(new Students(003, "shyam", 88.00));

    //    Collections.sort(stud);
stud.sort(Comparator.comparingDouble(Students::getMarks));

      for (Students s : stud)
      {
          System.out.println(s);
      }

    }
}
