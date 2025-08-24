package Java16;

public class Main {
    public static void main(String[] args)
    {
        StudentRecord student1 = new StudentRecord(1, "Mai");
        StudentRecord student2 = new StudentRecord(1, "Mai");

        System.out.println("Checking for content equality: "+student1.equals(student2));
        System.out.println("Printing Student object: "+student1.toString());
        System.out.println("Hashcode of student1: "+student1.hashCode());
        System.out.println("Hashcode of student2: "+student2.hashCode());
        System.out.println("-------------------------------");
        System.out.println("Id: "+student1.id());
        System.out.println("Name: "+student2.name());
        /*
        Constructor is auto generated to initialize fields inside Records!
        equals and hashCode are auto Overriden
        toString is also auto generated for fileds
        setters are not available to set values for fields
        fields can be accessed with getter methods like => id(), name(), etc
        records are final(immutable) & private
         */
    }
}
