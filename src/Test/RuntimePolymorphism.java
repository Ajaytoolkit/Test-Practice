package Test;


import javax.xml.catalog.CatalogException;

class Animal{

    public void sound()
    {
        System.out.println("Animal makes generic sound");
    }

}

class Dog extends Animal{
    @Override
    public void sound()
    {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal
{
    @Override
    public void sound()
    {
        System.out.println("Cat meows");
    }
}


public class RuntimePolymorphism {

    public static void main(String[] args) {

        Animal animal;

        animal = new Dog();
        animal.sound();

        animal = new Cat();
        animal.sound();

        animal = new Animal();
        animal.sound();
    }
}
