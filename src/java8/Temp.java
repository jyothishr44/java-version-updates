package java8;

class Parent{
    static int n=143;
    public static void show() {
        System.out.println("show() of Parent");
    }
}

class Child extends Parent{
    static int n=89;
   public static void show(){
        System.out.println("show() of child1");
    }
}

public class Temp
{
    public static void main(String[] args)
    {
        Child child = new Child();
        child.show();
        System.out.println(child.n);
    }
}
