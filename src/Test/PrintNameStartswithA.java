package Test;

public class PrintNameStartswithA {
    public static void main(String[] args) {

        String[] s ={"ajay", "ram", "akash", "vijay","adhyatma"};

        for (String e: s)
        {
            if(e.startsWith("a"))
            {
                System.out.println(e);
            }
        }

    }
}
