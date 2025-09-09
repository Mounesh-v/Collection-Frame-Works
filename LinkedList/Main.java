package LinkedList;

import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List linkedList = new LinkedList();
        linkedList.add(0, 20);
        linkedList.add(10);
        linkedList.add(1, 15);
        linkedList.remove(2);
        System.out.println(linkedList);
    }
}
