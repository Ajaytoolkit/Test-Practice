package Test;

import java.util.*;

public class DuplicateCharacters {

    static void duplicateChars(String inputString) {

// Creating a hashmap object.
        HashMap<Character, Integer> hash_map = new HashMap<>();
        char[] strArray = inputString.toCharArray();

        for (char c : strArray) {
            if (hash_map.containsKey(c)) {
                hash_map.put(c, hash_map.get(c) + 1);
            }

            else {
                hash_map.put(c, 1);
            }

        }
// Store the key values in a set and then get the number of each duplicate character.

        Set<Character> keys = hash_map.keySet();
        for (char c : keys) {

                System.out.print(c + "-->" + hash_map.get(c));

        }
        for (char c : keys) {
            if (hash_map.get(c) > 1) {
                System.out.println(c + "-->" + hash_map.get(c));
            }
        }

    }
    public static void main(String[] args) {

        String s = "AjayShanKarHajare";
        duplicateChars(s);
    }
}

