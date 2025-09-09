package Vector;

import java.util.Vector;

public class Main {
    public static void main(String[] args) {
        Vector<String> vector = new Vector<String>();
        vector.add("5");
        vector.add("10");
        vector.add("15");
        System.out.println(vector);
        vector.clear();
        System.out.println(vector);
    }
}
