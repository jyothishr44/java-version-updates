import java.util.*;
import static java.util.Collections.max;

public class Demo {
    public static void main(String[] args)
    {
        Map.Entry<String, Integer> entry = Map.entry("Mai", 589);

        System.out.println("Entry: "+entry);    //Entry: Mai=589
        System.out.println("Key: "+entry.getKey()); //Key: Mai
        System.out.println("Value: "+entry.getValue()); //Value: 589

        List<Integer> numbers = new ArrayList<>(){{
            add(589);
            add(143);
            add(305);
            add(14);
            add(305);
        }};
        Collections.reverse(numbers);
        System.out.println(Collections.frequency(numbers, 305));    //2
        System.out.println(max(numbers));   //589
        System.out.println(numbers.subList(0,4));   //[305, 14, 305, 143]

        Hashtable<Integer, Integer> freqMap = new Hashtable<>(){{
           put(10,5);
           put(305,1);
           put(10,2);
        }};
        System.out.println(freqMap.contains(5));    //false
    }
}
