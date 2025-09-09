package LinkedHashSet;

import java.util.LinkedHashSet;

public class Main {
    public static void main(String[] args) {
        LinkedHashSet<Integer> llst = new LinkedHashSet<Integer>();
        llst.add(5);
        llst.add(4);
        llst.add(4);
        llst.add(2);
        llst.add(10);
        System.out.println(llst);
        boolean bl = llst.contains(3);
        System.out.println("2 is prsent or not = " + bl);
        
    }
}
