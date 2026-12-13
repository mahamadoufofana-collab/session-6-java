package session_6.eng;
import java.util.LinkedList;

public class SampleLinkedList {
    public static void main(String[] args) {
        LinkedList<String> students = new LinkedList<String>();
        students.add("Arwa");
        students.add("Maryam");
        students.add("Yusuf");
        students.add("Joseph");
        students.add("Neva");

        System.out.print(students.get(2)); //get the specific value by index
        System.out.print(students.size()); //number of elements

        for (String name:students) {
            System.out.println(name);
        }

        students.remove(3); //remove Joseph, Neva shifts to index 3
        for (String name:students) {
            System.out.println(name);
        }

        students.set(3,"Dalia"); //replaces Neva
        for (String name:students) {
            System.out.println(name);
        }

        students.clear();
        System.out.print(students.size());
    }
}
