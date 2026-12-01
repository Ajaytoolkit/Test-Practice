package Test;

public class StringsCombinationPassword {

    public static void main(String[] args) {

            String a = "abcjklmvw";
            String b= "pqrexy";
            StringBuffer sb = new StringBuffer();
            int i;
            int j=0;

            for ( i = 0, j=0; i < a.length() && j<b.length(); i++, j++) {

                sb.append(a.charAt(i));
                sb.append(b.charAt(j));

            }

            if(i<a.length())
            {
                String str = a.substring(i);
                sb.append(str);
            }
            if(i<b.length())
            {
                String str = b.substring(i);
                sb.append(str);
            }
            System.out.println(sb);
    }
}
