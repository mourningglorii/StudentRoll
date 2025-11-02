import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(5, "Katrina", "Wilmington"));
        students.add(new Student(2, "Ryan", "Charlotte"));
        students.add(new Student(10, "Nolan", "Raleigh"));
        students.add(new Student(1, "Rejoice", "Durham"));
        students.add(new Student(4, "Kayla", "Fayetteville"));
        students.add(new Student(3, "Olivia", "Greenville"));
        students.add(new Student(8, "James", "Asheville"));
        students.add(new Student(7, "Sophia", "Boone"));
        students.add(new Student(9, "Liam", "Jacksonville"));
        students.add(new Student(6, "Emma", "Chapel Hill"));

        System.out.println("Original List:");
        for (Student s : students) {
            System.out.println(s);
        }

        System.out.println("\nSorted by Name:");
        SelectionSort.selectionSort(students, new NameComparator());
        for (Student s : students) {
            System.out.println(s);
        }

        System.out.println("\nSorted by Roll Number:");
        SelectionSort.selectionSort(students, new RollNoComparator());
        for (Student s : students) {
            System.out.println(s);
        }
    }
}
