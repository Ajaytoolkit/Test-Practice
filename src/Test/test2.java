package Test;

//import java.lang.classfile.Interfaces;

interface A
    {
         public void show();
    }

class test
{
     public static int Inte()
    {
        int a=9;
        System.out.println(a);
        return a;
    }
//     public static int Inte(int i)
//     {
//         return i;
//     }

}

public class test2 extends test {

    public static int Inte()
    {
        int i=1;
        System.out.println(i);
        return i;
    }
//    public static int Inte(int o)
//    {
//        int p=8;
//        return p;
//    }

//public  display()
//{
//    System.out.println("display1");
//}

    public static void main(String[] args) {
     int o=   test.Inte();
        System.out.println(o);

//      int k =   test2.Inte(1);
//        System.out.println(k);
//
       test t1 = new test2();
        t1.Inte();

        A obj = () -> System.out.println("in show");
        obj.show();

//      A obj = new A() {
//          @Override
//          public void show() {
//
//          }
//      };



        //        String s1="123456";
//        String s2="123456";
//        boolean result1 = Pattern.matches(s1,s2);
//        System.out.println(result1);
    }
}
