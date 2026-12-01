package Test;

public class RemoveDuplicateCharactersFromOneStringtoAnother {
    //O/p = ngore
    public static void main(String[] args) {
        String s1 = "Bangalore";
        String s2 = "bala";

        String s1Lower = s1.toLowerCase();
        StringBuffer sb = new StringBuffer();

        for(char c: s1Lower.toCharArray())
        {
            if(s2.indexOf(c)== -1)
            {
              sb.append(c);
            }
        }
        System.out.println(sb);
    }





}
