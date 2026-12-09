package Java_collection_Frameworks;

import java.util.LinkedList;

public class LinkedListManagement {
    public static void main(String[] args) {
        LinkedList <Integer> nums = new LinkedList<>();
        nums.add(10);
        nums.add(20);
        nums.add(30);
        nums.add(40);
        nums.add(50); 

        nums.addFirst(100);
        nums.addLast(200);

        nums.removeFirst();
        nums.removeLast();

        System.out.println(nums);

    }
    
}
