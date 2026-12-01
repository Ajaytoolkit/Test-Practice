package Test;

public abstract class absClass
{
    int a=2;
   absClass()
  {
  }
    public abstract void makeSound();
}

 class horse extends absClass
 {
    @Override
    public void makeSound()
    {
        System.out.println("roaring");
    }

     public static void main(String[] args)
     {
         horse h = new horse();
         h.makeSound();
     }
}