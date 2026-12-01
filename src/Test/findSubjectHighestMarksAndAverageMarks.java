package Test;

import java.util.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class findSubjectHighestMarksAndAverageMarks {
    public static void main(String[] args) {

        int highestMarks=Integer.MIN_VALUE;
        int minMarks= Integer.MAX_VALUE;
        String Subject="";
        int sum = 0;
        double AvgMarks=0.0;

        Map<String, Integer> marks = new LinkedHashMap<>();
        marks.put("English", 40);
        marks.put("Maths", 42);
        marks.put("Science", 33);

        for(Map.Entry<String, Integer> entry : marks.entrySet())
        {
          //  Map.Entry<String.Integer> entry: marks.entrySet();
            String sub= entry.getKey();
            int mark = entry.getValue();

            if(mark > highestMarks)
            {
                highestMarks = mark;
                Subject = sub;
            }
        }
        System.err.println("Subject - "+Subject+" highestMarks "+highestMarks);


       for(Integer i : marks.values())
       {
           highestMarks = Math.max(highestMarks, i);
           minMarks = Math.min(minMarks, i);
           sum = sum+i;
       }
        System.out.println("highest Marks - "+highestMarks);
        System.out.println("min Marks - "+minMarks);
        System.out.println("sum - "+sum);
        AvgMarks = sum/marks.size();
        System.out.println("AvgMarks - "+AvgMarks);
    }
}
