public class Main {
    public static void main(String[] args) {
        Student student = new Student();
        student.name = "Amina";
        student.age = 20;

        System.out.println("Name: " + student.name);
        System.out.println("Age: " + student.age);
    }
}

class Student {
    public String name;
    public int age;
}
