package Test;

import java.util.HashMap;

public class OccuranceOfWordInSentence {


    public static void main(String args[])
    {
        String str = "This.is java,test java language test";

        HashMap<String,Integer> hm = new HashMap<String, Integer>();

        String regrex ="[.\\s\\,]";
        String[] strArr= str.split(regrex);

        for(String s : strArr)
        {
            if(hm.containsKey(s))
            {
                hm.put(s,hm.get(s)+1);
            }
            else
            {
                hm.put(s,1);
            }

        }
        System.out.println(hm);







    }
}
