package HashSet;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<String> bookSet = new HashSet<>();

        // Adding books
        bookSet.add("Book A");
        bookSet.add("Book B");
        bookSet.add("Book C");
        bookSet.add("Book A");
        System.out.println(bookSet);
        System.out.println(bookSet.contains("Book B"));
    }
}
