package School;

public class Student {
    private String name;
    private int studentID;
    private static int nextID = 1;

    public Student(String name, int studentID) {
        this.name = name;
        this.studentID = studentID;
    }

    public Student(String name) {
        this.name = name;
        this.studentID = nextID;
        nextID++;
    }

    public String toString(){
        return "name = " + this.name + ", studentID = " + this.studentID;
    }
}
