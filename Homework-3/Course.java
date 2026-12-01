package system_desing;

public class Course {

    private String courseName;
    private int capacity;

    private Student[] students;
    private int count = 0;

    public Course(String courseName, int capacity) {
        this.courseName = courseName;
        this.capacity = capacity;
        students = new Student[capacity];
    }

    public boolean addStudent(Student student) {

        if (count >= capacity) {
            System.out.println("Course is full!");
            return false;
        }

        for (int i = 0; i < count; i++) {

            if (students[i].getId() == student.getId()) {
                System.out.println("Student already enrolled!");
                return false;
            }
        }

        students[count] = student;
        count++;

        return true;
    }

    public void showStudents() {

        System.out.println("Course: " + courseName);

        for (int i = 0; i < count; i++) {

            System.out.println(
                    students[i].getName() + " - " +
                            students[i].getId()
            );
        }
    }
}
