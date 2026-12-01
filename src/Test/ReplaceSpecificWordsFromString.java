package Test;

import java.util.Arrays;

public class ReplaceSpecificWordsFromString {

    public static void main(String[] args) {
        String str = "ajay shankar ajay shankar";
        // str = str.replace("ajay", "sunny");
        // System.out.println("Replace words using replace method - "+str);

        String target = "ajay";
        String replace = "sunny";

        String[] parts = str.split(" ");

        for (int i = 0; i < parts.length; i++) {
            if (parts[i].equals(target)) {
                parts[i] = replace;
            }
        }
        String result = String.join(" ", parts);
        System.out.println(result);



    }
}
