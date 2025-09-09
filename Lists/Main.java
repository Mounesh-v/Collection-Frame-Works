package Lists;

import java.util.ArrayList;
import java.util.List;

public class Main {
   public static void main(String[] args) {
    List<String> fruits = new ArrayList<>(); 
    fruits.add("apple");
    fruits.add("Banana");
    fruits.add("Graps");
    System.out.println("First Fruit is "+ fruits.get(0));
    System.out.println("Total Fruit is "+ fruits.size()+" & "+fruits);
    System.out.println("Remove Fruit is "+ fruits.remove("Banana"));
    System.out.println("After removing = "+ fruits);
   }
}
