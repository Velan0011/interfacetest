package interfacetest;
@FunctionalInterface
interface Student {
    void display();
}

public class StudentMain {
    public static void main(String[] args) {
        Student student = () -> {
            String name = "Anand";
            int age = 22;
            String department = "Java";

            System.out.println("Student Name: " + name);
            System.out.println("Age: " + age);
            System.out.println("Department: " + department);
        };

        student.display();
    }
}