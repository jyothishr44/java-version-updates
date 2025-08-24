package Java16;

public class PatternMatching {
    public static void main(String[] args)
    {
        Animal animal = Math.random()>0.5 ? new Cat() : new Dog();

        if(animal instanceof Dog dog){
            dog.bark();
        }
    }
}
