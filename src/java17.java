
sealed class Engine permits ElectricEngine, PetrolEngine{
    public void start(){
        System.out.println("Engine is stated!");
    }
}
non-sealed class ElectricEngine extends Engine{
    void run(){
        System.out.println("electric engine is running..!");
    }
}

final class PetrolEngine extends Engine{
    void go(){
        System.out.println("PetrolEngine is running..!");
    }
}
public class java17
{
    public static void main(String[] args)
    {
        ElectricEngine electricEngine = new ElectricEngine();
        electricEngine.start();
        electricEngine.run();
        System.out.println("________________________________");
        PetrolEngine petrolEngine = new PetrolEngine();
        petrolEngine.start();
        petrolEngine.go();
    }
}
