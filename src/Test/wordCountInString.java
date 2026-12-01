package Test;

public class wordCountInString {
    public static void main(String[] args) {

        String str = "ajay12shankar3hajare78iopdif8ram";
        String regrex = "[0-9]";
        String[] num = str.split(regrex);
        int wordCount=0;

        for(String s : num)
        {
            if (s!="")
            {
                wordCount++;
            }
        }

        System.out.println(wordCount);
        }

}
