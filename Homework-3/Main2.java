package system_desing;

public class Main2 {

    public static void main(String[] args) {

        Student s1 = new Student("Armine", 1);
        Student s2 = new Student("Ani", 2);
        Student s3 = new Student("Karina", 3);
        Student s4 = new Student("Arame", 4);
        Student s5 = new Student("David", 5);
        Student s6 = new Student("Gabriel",6);

        Course c1 = new Course("Java", 4);
        Course c2 = new Course("Python", 4);

        s1.enroll(c1);
        s2.enroll(c1);
        s3.enroll(c1);

        s3.enroll(c2);
        s4.enroll(c2);
        s5.enroll(c2);
        s6.enroll(c2);

        c1.showStudents();

        System.out.println();

        c2.showStudents();
    }
}
