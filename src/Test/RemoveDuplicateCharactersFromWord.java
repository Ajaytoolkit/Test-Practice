package Test;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class RemoveDuplicateCharactersFromWord {
    public static void main(String[] args) {
        ConcurrentHashMap<String,String> cm = new ConcurrentHashMap<>();
        cm.put("1","one");
        cm.put("2","two");
        cm.put("3","three");
        cm.put("4","four");

        System.out.println(cm);

        cm.putIfAbsent("5","five");

        System.out.println(cm);

        String s = cm.remove("5");
        System.out.println(cm);

    }
}
