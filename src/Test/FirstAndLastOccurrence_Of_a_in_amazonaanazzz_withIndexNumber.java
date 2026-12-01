package Test;

public class FirstAndLastOccurrence_Of_a_in_amazonaanazzz_withIndexNumber {

    public static void main (String[] args)
    {
        String text = "amazonaanazzz";

        int firstIndex= -1;
        int lastIndex=-1;

        System.out.println("First index of a is "+text.indexOf('a'));
        System.out.println("Last index of a is "+text.lastIndexOf('a'));

        for (int i = 0; i < text.length(); i++)
        {
              if (text.charAt(i) == 'a')
              {
                  if (firstIndex == -1)
                  {
                      firstIndex = i;
                  }

                  lastIndex =i;
              }
        }

        if (firstIndex != -1)
        {
            System.out.println("First Index of a is "+firstIndex);
            System.out.println("Last Index of a is "+lastIndex);
        }
        else {
            System.out.println("a not found in the string");
        }
    }
}
