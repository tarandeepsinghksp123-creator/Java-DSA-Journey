package Java_collection_Frameworks;

import java.util.ArrayList;

public class StudentManagement {
    public static void main(String[] args) {
        ArrayList <String> student = new ArrayList<>();
        student.add("Taran");
        student.add("Rahul");
        student.add("Rahul");
        student.add("Saurabh");
        student.add("Vishay");

        System.out.println(student);
        System.out.println(student.size());
        System.out.println(student.set(2,"Adi"));
        System.out.println(student.remove(1));
        System.out.println(student.contains("Taran"));

        System.out.println(student);
    }
    
}
