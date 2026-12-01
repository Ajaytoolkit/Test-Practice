package Test;

public class ReverseHalfWord {

    public static void main(String[] args) {

        String s = "kanyakumari";
        int mid = s.length() / 2;

        String midS = s.substring(mid);

        String rStr="",rStr1="";

        for(int i=0; i<mid; i++)
        {
            rStr= s.charAt(i) + rStr;
        }

        System.out.println(rStr.concat(midS));


        for(int i=mid; i<s.length(); i++)
        {
            rStr1= s.charAt(i) + rStr1;
        }

        System.out.println(rStr1.concat(midS));
    }
}
