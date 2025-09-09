package Lists;

import java.util.List;
import java.util.ArrayList;

public class Number {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<Integer>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(2, 25);
        // list.add("shivam"); // When using the Wrapper classes then this line give
        // error
        System.out.println(list);
    }
}