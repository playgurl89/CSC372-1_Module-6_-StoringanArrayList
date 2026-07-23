import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(3, "Lilly", "San Francisco"));
        students.add(new Student(1, "Sam", "Seattle"));
        students.add(new Student(5, "John", "Boulder Creek"));
        students.add(new Student(2, "Max", "Santa Clara"));
        students.add(new Student(4, "Taylor", "Chicago"));
        students.add(new Student(8, "Reed", "Miami"));
        students.add(new Student(6, "Gracie", "Green Bay"));
        students.add(new Student(7, "Dale", "Houston"));
        students.add(new Student(10, "Roger", "New York"));
        students.add(new Student(9, "Laura", "New Orleans"));

        System.out.println("Sorted by Name:");
        SelectionSort.sort(students, new NameComparator());

        for (Student student : students) {
            System.out.println(student);
        }

        System.out.println("\nSorted by Roll Number:");
        SelectionSort.sort(students, new RollNoComparator());

        for (Student student : students) {
            System.out.println(student);
        }
    }
}