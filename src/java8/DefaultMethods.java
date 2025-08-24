package java8;

interface Interface1 {
    public default void display(){
        System.out.println("Display of Interface1");
    }
}

interface Interface2 {
    public default void display(){
        System.out.println("Display of Interface2");
    }
}

public class DefaultMethods implements Interface1, Interface2
{
    public static void main(String[] args)
    {
        DefaultMethods obj = new DefaultMethods();
        obj.display();
    }

    @Override
    public void display() {
        System.out.println("display of DefaultMethods");
//        Interface1.super.display();
//        Interface2.super.display();
    }
}
