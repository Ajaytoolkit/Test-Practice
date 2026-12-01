package Test;

public class ReverseSentenceWithoutSplitFunction {
    public static void main(String[] args) {

        String s = "i am automation tester ";
        String word="", rsen="";

        for( char c : s.toCharArray())
        {
            if(c !=' ')
            {
                word= word+c;
            }
            else
            {
                rsen=word+" "+rsen;
                word="";
            }

        }
        System.out.println(rsen);

    }
}
