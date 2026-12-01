package Test;

public class ReverseStringWithoutChangingPosition {
    public static void main(String[] args) {

        String s = "i am automation Tester ";
        String word = "", rsen = "";

        char[] ss = s.toCharArray();
        for (int i = 0; i < s.length() ; i++) {
            char e = ss[i];
        }
        for (char c : s.toCharArray()) {

            if(c!= ' ')
            {
                word= c+word;
            }
            else {
                rsen= rsen+word+"  ";
                word="";
            }


        }
        System.out.println(rsen);

    }
}
