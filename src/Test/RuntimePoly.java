package Test;

 class animal1
{
    public void sound1()
    {
        System.out.println("Animal makes sound");
    }

}

class cow extends animal1
{
    public void sound1()
    {
        System.out.println("humbaa");
    }
}

class bufallo extends animal1
{
    public void sound1()
    {
        System.out.println("Doodhhh");
    }
}

public class RuntimePoly {

    public static void main(String[] args) {
        cow c = new cow();
        c.sound1();

        bufallo b = new bufallo();
        b.sound1();

        animal1 a = new cow();
        a.sound1();
    }
}
