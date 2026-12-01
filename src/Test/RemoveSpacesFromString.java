package Test;

public class RemoveSpacesFromString {
    public static void main(String[] args) {

        String s = "i am Ajay hajare";
        StringBuilder sb = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (c != ' ') {
                sb.append(c);
            }
        }

        System.out.println(sb);
    }
}
