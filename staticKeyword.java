package oops;

class Student {
    static String college = "ABC";
}

public class staticKeyword {
    public static void main(String[] args) {

        System.out.println(Student.college);

        Student.college = "XYZ";

        System.out.println(Student.college);
    }
}
