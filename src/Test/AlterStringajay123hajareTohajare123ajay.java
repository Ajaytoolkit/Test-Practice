package Test;

public class AlterStringajay123hajareTohajare123ajay {

    public static void main(String[] args) {
        String original = "ajay123hajare";

       String numbers = original.replaceAll("[^0-9]","");
        int add=0;
       char[] c = numbers.toCharArray();
        for (int i = 0; i < c.length; i++) {
            int n = Character.getNumericValue(c[i]);

             add +=n;

        }
        System.out.println(add);

       String firstPart = original.substring(0, original.indexOf(numbers));
       int i1 =original.indexOf(numbers);
       int i =original.indexOf(numbers)+ numbers.length();

       String lastPart = original.substring(original.indexOf(numbers)+ numbers.length());

       String alterStr = lastPart.concat(numbers).concat(firstPart) ;

       System.out.println(alterStr);

    }
}
