package Test;

public class ReverseLargestSmallestWordsFromSentence {
    public static String reverse(String s)
    {
        return new StringBuilder(s).reverse().toString();
    }
    public static void main(String[] args) {

//ajit rahul pandurang pise small large word reverse

        String str = "ajits rahul pandurang pise";

        String[] strArr = str.split(" ");

        String LargestWord=strArr[0];
        String SmallestWord= strArr[0];

        //smallest word
        for (String s : strArr)
        {
            int sl= s.length();
            if( s.length()< SmallestWord.length())
            {
                SmallestWord= s;
            }
        }
        //Largest word
        for (String q : strArr)
        {
            int ll= q.length();
            if(q.length()> LargestWord.length())
            {
                LargestWord = q;
            }
        }

        String smallestReverse = reverse(SmallestWord);
        String largestReverse = reverse(LargestWord);

        String result=str;
        System.out.println(str);

        result = result.replace(SmallestWord, smallestReverse);
        result = result.replace(LargestWord, largestReverse);
        System.out.println("Modified reverse string - "+result);

    }
}
