package Test;

public class replaceCharacterFromWordString {
    public static void main(String[] args) {

        String name = "hajare";
        StringBuilder sb = new StringBuilder();

        for(char c : name.toCharArray())
        {
            if(c=='a')
            {
                sb.append('*');
            }
            else
            {
                sb.append(c);
            }
        }
        System.out.println(sb.toString());
    }
}
